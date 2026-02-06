package com.example.agent.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;
import org.springframework.ai.chat.prompt.PromptTemplate;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class AgentServiceTest {

    @Value("classpath:/templates/prompt.st")
    private Resource ragPromptTemplate;

    @Test
    void testPromptTemplateCompilation() {
        PromptTemplate promptTemplate = new PromptTemplate(ragPromptTemplate);
        // This is expected to throw STException if {{meeting_notes}} is used and not recognized
        promptTemplate.createMessage(Map.of("meeting_notes", "test notes"));
    }
}
