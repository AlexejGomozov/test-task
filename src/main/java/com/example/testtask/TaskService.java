package com.example.testtask;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TaskService {

    private final CorrectionTaskRepository repo;

    public TaskService(CorrectionTaskRepository repo) {
        this.repo = repo;
    }

    public UUID create(Language language, String text) {
        CorrectionTask t = new CorrectionTask();
        t.setLanguage(language);
        t.setOriginalText(text);
        t.setStatus(TaskStatus.NEW);
        repo.save(t);
        return t.getId();
    }

    public GetTaskResponse get(UUID id) {
        CorrectionTask t = repo.findById(id).orElseThrow(() -> new TaskNotFoundException(id));

        String corrected = (t.getStatus() == TaskStatus.DONE) ? t.getCorrectedText() : null;
        String error = (t.getStatus() == TaskStatus.ERROR) ? t.getErrorMessage() : null;

        return new GetTaskResponse(t.getId(), t.getStatus(), corrected, error);
    }
}
