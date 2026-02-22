package com.example.testtask;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SpellerCorrectionApplierTest {

    @Test
    void appliesCorrectionsRightToLeft() {
        String chunk = "Helo wrld";
        YandexSpellerError err1 = new YandexSpellerError(0, 4, "Helo", List.of("Hello"));
        YandexSpellerError err2 = new YandexSpellerError(5, 4, "wrld", List.of("world"));

        String corrected = SpellerCorrectionApplier.apply(chunk, List.of(err1, err2));
        assertEquals("Hello world", corrected);
    }

    @Test
    void skipsErrorsWithoutSuggestions() {
        String chunk = "Helo wrld";
        YandexSpellerError err1 = new YandexSpellerError(0, 4, "Helo", List.of());
        YandexSpellerError err2 = new YandexSpellerError(5, 4, "wrld", List.of("world"));

        String corrected = SpellerCorrectionApplier.apply(chunk, List.of(err1, err2));
        assertEquals("Helo world", corrected);
    }

    @Test
    void ignoresInvalidPositions() {
        String chunk = "text";
        YandexSpellerError err = new YandexSpellerError(100, 5, "oops", List.of("fix"));
        String corrected = SpellerCorrectionApplier.apply(chunk, List.of(err));
        assertEquals("text", corrected);
    }
}
