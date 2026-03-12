package com.example.aiassistant.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ConversationHistory {

    private String userId;

    private String sessionId;
    private List<String> messages = new ArrayList<>();
    private long createdAt;

    public ConversationHistory() {
    }

    public ConversationHistory(String userId, String sessionId) {
        this.userId = userId;
        this.sessionId = sessionId;
        this.createdAt = System.currentTimeMillis();
    }

    public void addMessage(String message) {
        messages.add(message);
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }

    public List<String> getMessages() { return messages; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ConversationHistory other = (ConversationHistory) obj;
        return Objects.equals(sessionId, other.sessionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sessionId);
    }

}
