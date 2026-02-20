package com.example.testtask;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class SpellerCorrectionApplier {
    private SpellerCorrectionApplier() {}

    public static String apply(String chunk, List<YandexSpellerError> errors) {
        if (chunk == null || chunk.isEmpty() || errors == null || errors.isEmpty()) return chunk;

        // Важно: применяем справа налево, чтобы позиции (pos) не съезжали
        List<YandexSpellerError> sorted = new ArrayList<>(errors);
        sorted.sort(Comparator.comparingInt(YandexSpellerError::pos).reversed());

        StringBuilder sb = new StringBuilder(chunk);

        for (YandexSpellerError e : sorted) {
            if (e.s() == null || e.s().isEmpty()) continue; // нет вариантов — пропускаем
            String replacement = e.s().get(0); // берём 1-й вариант исправления

            int start = e.pos();
            int end = Math.min(start + e.len(), sb.length());
            if (start < 0 || start >= sb.length() || start >= end) continue;

            sb.replace(start, end, replacement);
        }

        return sb.toString();
    }
}
