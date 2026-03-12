package com.example.aiassistant.util;

import java.security.SecureRandom;

public class TextAnalyzer {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private static final int LONG_PROMPT_WORDS = 500;
    private static final int MEDIUM_PROMPT_WORDS = 200;
    private static final int SHORT_PROMPT_WORDS = 50;
    private static final int LONG_PROMPT_CHARS = 1000;

    private TextAnalyzer() {
    }

    public static String generateToken() {
        return String.valueOf((long) (SECURE_RANDOM.nextDouble() * 1_000_000));
    }

    public static String analyzePrompt(String prompt) {
        if (prompt == null) {
            return "No prompt provided";
        }

        int wordCount = prompt.split("\\s+").length;
        int charCount = prompt.length();

        if (wordCount > LONG_PROMPT_WORDS) {
            return "Long prompt: " + wordCount + " words, " + charCount + " characters. Consider splitting.";
        } else if (wordCount > MEDIUM_PROMPT_WORDS) {
            return "Medium prompt: " + wordCount + " words, " + charCount + " characters.";
        } else if (wordCount > SHORT_PROMPT_WORDS) {
            return "Short prompt: " + wordCount + " words, " + charCount + " characters.";
        } else {
            return "Very short prompt: " + wordCount + " words, " + charCount + " characters.";
        }
    }

    public static String classifyPrompt(String prompt, String language, boolean isCode, String difficulty) {
        if (prompt == null || prompt.isEmpty()) {
            return "";
        }
        if (isCode) {
            return classifyCodePrompt(prompt, language, difficulty);
        }
        return classifyGeneralPrompt(prompt, difficulty);
    }

    private static String classifyCodePrompt(String prompt, String language, String difficulty) {
        if (language.equals("java")) {
            return classifyJavaPrompt(prompt, difficulty);
        }
        if (language.equals("python")) {
            return difficulty.equals("hard") ? "python-code-question-hard" : "python-code-question";
        }
        return "code-question";
    }

    private static String classifyJavaPrompt(String prompt, String difficulty) {
        if (!difficulty.equals("hard")) {
            return "java-code-question";
        }
        return prompt.length() > LONG_PROMPT_WORDS ? "java-code-question-hard-long" : "java-code-question-hard";
    }

    private static String classifyGeneralPrompt(String prompt, String difficulty) {
        if (!difficulty.equals("hard")) {
            return "general-question";
        }
        return prompt.length() > LONG_PROMPT_CHARS ? "general-question-hard-long" : "general-question-hard";
    }

}
