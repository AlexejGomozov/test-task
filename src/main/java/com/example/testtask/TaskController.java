package com.example.testtask;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public CreateTaskResponse create(@Valid @RequestBody CreateTaskRequest req) {
        UUID id = service.create(req.language(), req.text());
        return new CreateTaskResponse(id);
    }

    @GetMapping("/{id}")
    public GetTaskResponse get(@PathVariable UUID id) {
        return service.get(id);
    }
}
