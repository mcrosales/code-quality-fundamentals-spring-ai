package com.example.aiassistant.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class TextAnalyzerTest {

    // --- generateToken ---

    @Test
    void generateTokenReturnsNonNullValue() {
        assertNotNull(TextAnalyzer.generateToken());
        assertFalse(TextAnalyzer.generateToken().isEmpty());
    }

    // --- analyzePrompt ---

    @Test
    void analyzePromptNull() {
        assertEquals("No prompt provided", TextAnalyzer.analyzePrompt(null));
    }

    @Test
    void analyzePromptVeryShort() {
        String result = TextAnalyzer.analyzePrompt("hello world");
        assertEquals(true, result.startsWith("Very short prompt"));
    }

    @Test
    void analyzePromptShort() {
        String prompt = "word ".repeat(51).trim();
        assertEquals(true, TextAnalyzer.analyzePrompt(prompt).startsWith("Short prompt"));
    }

    @Test
    void analyzePromptMedium() {
        String prompt = "word ".repeat(201).trim();
        assertEquals(true, TextAnalyzer.analyzePrompt(prompt).startsWith("Medium prompt"));
    }

    @Test
    void analyzePromptLong() {
        String prompt = "word ".repeat(501).trim();
        assertEquals(true, TextAnalyzer.analyzePrompt(prompt).startsWith("Long prompt"));
    }

    // --- classifyPrompt ---

    @Test
    void classifyPromptNullReturnsEmpty() {
        assertEquals("", TextAnalyzer.classifyPrompt(null, "java", true, "easy"));
    }

    @Test
    void classifyPromptEmptyReturnsEmpty() {
        assertEquals("", TextAnalyzer.classifyPrompt("", "java", true, "easy"));
    }

    @Test
    void classifyJavaEasy() {
        assertEquals("java-code-question", TextAnalyzer.classifyPrompt("question", "java", true, "easy"));
    }

    @Test
    void classifyJavaHardShort() {
        assertEquals("java-code-question-hard", TextAnalyzer.classifyPrompt("question", "java", true, "hard"));
    }

    @Test
    void classifyJavaHardLong() {
        String longPrompt = "a".repeat(501);
        assertEquals("java-code-question-hard-long", TextAnalyzer.classifyPrompt(longPrompt, "java", true, "hard"));
    }

    @Test
    void classifyPythonHard() {
        assertEquals("python-code-question-hard", TextAnalyzer.classifyPrompt("question", "python", true, "hard"));
    }

    @Test
    void classifyPythonEasy() {
        assertEquals("python-code-question", TextAnalyzer.classifyPrompt("question", "python", true, "easy"));
    }

    @Test
    void classifyOtherLanguage() {
        assertEquals("code-question", TextAnalyzer.classifyPrompt("question", "ruby", true, "easy"));
    }

    @Test
    void classifyGeneralEasy() {
        assertEquals("general-question", TextAnalyzer.classifyPrompt("question", "", false, "easy"));
    }

    @Test
    void classifyGeneralHardShort() {
        assertEquals("general-question-hard", TextAnalyzer.classifyPrompt("question", "", false, "hard"));
    }

    @Test
    void classifyGeneralHardLong() {
        String longPrompt = "a".repeat(1001);
        assertEquals("general-question-hard-long", TextAnalyzer.classifyPrompt(longPrompt, "", false, "hard"));
    }

}
