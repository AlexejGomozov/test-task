package com.example.testtask;

public final class YandexSpellerOptions {

    // по документации Яндекс Спеллера:
    // IGNORE_DIGITS = 2, IGNORE_URLS = 4
    private static final int IGNORE_DIGITS = 2;
    private static final int IGNORE_URLS = 4;
    // FIND_REPEAT_WORDS = 8, IGNORE_CAPITALIZATION = 512
    private static final int FIND_REPEAT_WORDS = 8;
    private static final int IGNORE_CAPITALIZATION = 512;

    private YandexSpellerOptions() {}

    public static int fromText(String text) {
        int options = FIND_REPEAT_WORDS | IGNORE_CAPITALIZATION;

        if (text != null && text.matches("(?s).*\\d.*")) {
            options |= IGNORE_DIGITS;
        }

        // простая детекция URL (ок для ТЗ)
        if (text != null && text.matches("(?is).*\\b(https?://\\S+|www\\.\\S+).*")) {
            options |= IGNORE_URLS;
        }

        // FIND_REPEAT_WORDS и IGNORE_CAPITALIZATION — всегда включены
        return options;
    }
}
