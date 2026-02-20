package com.example.testtask;

import java.util.ArrayList;
import java.util.List;

public final class TextChunker {
    private TextChunker() {}

    public static List<String> splitByMaxLen(String text, int maxLen) {
        if (text == null) return List.of();
        if (text.length() <= maxLen) return List.of(text);

        List<String> parts = new ArrayList<>();
        int i = 0;

        while (i < text.length()) {
            int end = Math.min(i + maxLen, text.length());

            // стараемся резать по пробелу, чтобы не ломать слова
            int cut = end;
            if (end < text.length()) {
                int lastSpace = text.lastIndexOf(' ', end - 1);
                if (lastSpace > i + 100) { // чтобы не резать слишком коротко
                    cut = lastSpace;
                }
            }

            parts.add(text.substring(i, cut));
            i = cut;
        }

        return parts;
    }
}
