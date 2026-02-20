package com.example.testtask;

import java.util.UUID;

public record GetTaskResponse(
        UUID id,
        TaskStatus status,
        String correctedText,
        String errorMessage
) {}
