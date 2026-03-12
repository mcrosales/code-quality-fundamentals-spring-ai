package com.example.aiassistant.controller;

import com.example.aiassistant.model.ConversationHistory;
import com.example.aiassistant.service.ConversationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ConversationControllerTest {

    private ConversationController controller;
    private ConversationService conversationService;

    @BeforeEach
    void setUp() {
        conversationService = mock(ConversationService.class);
        controller = new ConversationController(conversationService);
    }

    @Test
    void startConversationDelegatesToService() {
        ConversationHistory history = new ConversationHistory("user1", "session-1");
        when(conversationService.startConversation("user1")).thenReturn(history);
        assertEquals(history, controller.startConversation("user1"));
    }

    @Test
    void addMessageDelegatesToService() {
        String result = controller.addMessage("session-1", "Hello!");
        verify(conversationService).addMessage("session-1", "Hello!");
        assertEquals("Message added", result);
    }

    @Test
    void getConversationDelegatesToService() {
        ConversationHistory history = new ConversationHistory("user1", "session-1");
        when(conversationService.getConversation("session-1")).thenReturn(history);
        assertEquals(history, controller.getConversation("session-1"));
    }

    @Test
    void getSummaryDelegatesToService() {
        when(conversationService.summarizeConversation("session-1")).thenReturn("Summary");
        assertEquals("Summary", controller.getSummary("session-1"));
    }

}
