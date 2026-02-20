package com.example.testtask;

import java.time.Instant;

public record ApiError(
        String errorMessage,
        int errorCode,
        Instant timestamp,
        String path
) {}