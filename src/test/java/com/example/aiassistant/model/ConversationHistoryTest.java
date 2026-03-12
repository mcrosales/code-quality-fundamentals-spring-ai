package com.example.aiassistant.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConversationHistoryTest {

    @Test
    void constructorSetsAllFields() {
        ConversationHistory history = new ConversationHistory("user1", "session-1");
        assertEquals("user1", history.getUserId());
        assertEquals("session-1", history.getSessionId());
        assertTrue(history.getCreatedAt() > 0);
        assertTrue(history.getMessages().isEmpty());
    }

    @Test
    void settersUpdateFields() {
        ConversationHistory history = new ConversationHistory();
        history.setUserId("user2");
        history.setSessionId("session-2");
        history.setCreatedAt(12345L);
        assertEquals("user2", history.getUserId());
        assertEquals("session-2", history.getSessionId());
        assertEquals(12345L, history.getCreatedAt());
    }

    @Test
    void addMessageAppendsToList() {
        ConversationHistory history = new ConversationHistory("user1", "session-1");
        history.addMessage("Hello");
        history.addMessage("World");
        assertEquals(2, history.getMessages().size());
        assertEquals("Hello", history.getMessages().get(0));
    }

    @Test
    void equalsSameObject() {
        ConversationHistory history = new ConversationHistory("user1", "session-1");
        assertEquals(history, history);
    }

    @Test
    void equalsNull() {
        ConversationHistory history = new ConversationHistory("user1", "session-1");
        assertNotEquals(null, history);
    }

    @Test
    void equalsDifferentClass() {
        ConversationHistory history = new ConversationHistory("user1", "session-1");
        assertFalse(history.equals("session-1"));
    }

    @Test
    void equalsSameSessionId() {
        ConversationHistory a = new ConversationHistory("user1", "session-1");
        ConversationHistory b = new ConversationHistory("user2", "session-1");
        assertEquals(a, b);
    }

    @Test
    void equalsDifferentSessionId() {
        ConversationHistory a = new ConversationHistory("user1", "session-1");
        ConversationHistory b = new ConversationHistory("user1", "session-2");
        assertNotEquals(a, b);
    }

    @Test
    void hashCodeConsistentWithEquals() {
        ConversationHistory a = new ConversationHistory("user1", "session-1");
        ConversationHistory b = new ConversationHistory("user2", "session-1");
        assertEquals(a.hashCode(), b.hashCode());
    }

}
