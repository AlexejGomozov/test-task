package com.example.testtask;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class TaskProcessor {

    // Ограничение Яндекс Speller: текст > 10_000 нужно резать на части
    private static final int MAX_LEN = 10_000;

    private final CorrectionTaskRepository repo;
    private final YandexSpellerClient client;

    public TaskProcessor(CorrectionTaskRepository repo, YandexSpellerClient client) {
        this.repo = repo;
        this.client = client;
    }

    @Transactional
    public void processBatch() {
        // Берём до 10 задач со статусом NEW (очередь на обработку)
        List<CorrectionTask> tasks = repo.findTop10ByStatusOrderByCreatedAt(TaskStatus.NEW);

        for (CorrectionTask t : tasks) {
            try {
                // Помечаем задачу как "в обработке"
                t.setStatus(TaskStatus.PROCESSING);
                repo.save(t);

                // Вычисляем options для Яндекса (IGNORE_DIGITS / IGNORE_URLS)
                int options = YandexSpellerOptions.fromText(t.getOriginalText());

                // Режем текст на chunks <= 10_000
                List<String> chunks = TextChunker.splitByMaxLen(t.getOriginalText(), MAX_LEN);

                // Отправляем все chunks одним запросом checkTexts
                List<List<YandexSpellerError>> errorsByChunk =
                        client.checkTexts(t.getLanguage(), options, chunks);

                // Защита: если Яндекс вернул null — считаем это ошибкой
                if (errorsByChunk == null) {
                    throw new IllegalStateException("Speller returned null response");
                }

                // Применяем исправления к каждому chunk и склеиваем обратно
                StringBuilder corrected = new StringBuilder();
                for (int i = 0; i < chunks.size(); i++) {
                    List<YandexSpellerError> errs = errorsByChunk.get(i);
                    corrected.append(SpellerCorrectionApplier.apply(chunks.get(i), errs));
                }

                // Сохраняем результат и ставим DONE
                t.setCorrectedText(corrected.toString());
                t.setStatus(TaskStatus.DONE);
                repo.save(t);

            } catch (Exception ex) {
                // Любая ошибка при обработке -> ERROR + сохраняем сообщение
                t.setStatus(TaskStatus.ERROR);
                t.setErrorMessage(ex.getMessage());
                repo.save(t);
            }
        }
    }
}