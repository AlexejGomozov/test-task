package com.example.testtask;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class YandexSpellerOptionsTest {

    @Test
    void alwaysIncludesRepeatAndIgnoreCaps() {
        int options = YandexSpellerOptions.fromText("plain text");
        // базовые флаги: FIND_REPEAT_WORDS (8) + IGNORE_CAPITALIZATION (512)
        assertEquals(520, options);
    }

    @Test
    void addsIgnoreDigitsWhenTextHasNumbers() {
        int options = YandexSpellerOptions.fromText("text with 123");
        assertEquals(520 | 2, options);
    }

    @Test
    void addsIgnoreUrlsWhenTextHasUrl() {
        int options = YandexSpellerOptions.fromText("visit https://example.com now");
        assertEquals(520 | 4, options);
    }

    @Test
    void addsBothDigitsAndUrlsFlags() {
        int options = YandexSpellerOptions.fromText("123 https://example.com");
        assertEquals(520 | 2 | 4, options);
    }
}
