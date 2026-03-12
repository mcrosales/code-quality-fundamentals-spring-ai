package com.example.aiassistant.service;

import com.example.aiassistant.model.ConversationHistory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ConversationService {

    private static final Logger logger = LoggerFactory.getLogger(ConversationService.class);

    private Map<String, ConversationHistory> conversations = new HashMap<>();

    public ConversationHistory startConversation(String userId) {
        String sessionId = generateSessionId();
        ConversationHistory history = new ConversationHistory(userId, sessionId);
        conversations.put(sessionId, history);
        logger.info("Conversation started for user: {}", userId);
        return history;
    }

    public void addMessage(String sessionId, String message) {
        ConversationHistory history = conversations.get(sessionId);
        if (history == null) {
            logger.warn("Session not found: {}", sessionId);
            return;
        }
        history.addMessage(message);
        logger.info("Message added to session: {}", sessionId);
    }

    public ConversationHistory getConversation(String sessionId) {
        ConversationHistory history = conversations.get(sessionId);
        if (history == null) {
            return null;
        }
        logger.info("Retrieving conversation: {}", history.getSessionId());
        return history;
    }

    public String summarizeConversation(String sessionId) {
        ConversationHistory history = conversations.get(sessionId);
        if (history == null) {
            return "Conversation not found";
        }

        StringBuilder summary = new StringBuilder();
        summary.append("Conversation summary for user: ").append(history.getUserId()).append("\n");
        summary.append("Total messages: ").append(history.getMessages().size()).append("\n");
        for (String msg : history.getMessages()) {
            summary.append("- ").append(msg).append("\n");
        }
        return summary.toString();
    }

    public Map<String, ConversationHistory> getAllConversations() {
        return conversations;
    }

    private String generateSessionId() {
        return "session-" + System.currentTimeMillis();
    }

}
