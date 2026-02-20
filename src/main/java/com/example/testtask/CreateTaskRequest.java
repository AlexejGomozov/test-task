package com.example.testtask;

import jakarta.validation.constraints.NotNull;

public record CreateTaskRequest(
        @NotNull Language language,
        @ValidText String text
) {}