package com.example.testtask;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TextChunkerTest {

    // Юнит-тест: проверяем, что разбиение на части <= maxLen работает и текст не теряется.
    @Test
    void splitByMaxLen_splitsAndKeepsContent() {
        String text = "a ".repeat(12000); // длина > 10_000
        List<String> chunks = TextChunker.splitByMaxLen(text, 10_000);

        assertTrue(chunks.size() >= 2, "Should be split into multiple chunks");
        for (String c : chunks) {
            assertTrue(c.length() <= 10_000, "Chunk length must be <= 10_000");
        }

        String joined = String.join("", chunks);
        assertEquals(text, joined, "Joined chunks must equal original text");
    }
}
