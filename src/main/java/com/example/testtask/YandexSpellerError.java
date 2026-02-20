package com.example.testtask;

import java.util.List;

public record YandexSpellerError(
        int pos,
        int len,
        String word,
        List<String> s
) {}
