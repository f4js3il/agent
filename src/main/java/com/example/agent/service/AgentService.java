package com.example.agent.service;

import com.example.agent.payload.Answer;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.model.tool.ToolCallingChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AgentService {

    private final ChatClient chatClient;

    @Value("classpath:/templates/prompt.st")
    private Resource ragPromptTemplate;

    @Autowired
    public AgentService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }
    public Answer analyze(String request) {

        PromptTemplate promptTemplate = new PromptTemplate(ragPromptTemplate);
        Message userMessage = promptTemplate.createMessage(Map.of("meeting_notes", request));

        return chatClient
                .prompt(new Prompt(userMessage))
                .call()
                .entity(Answer.class);
    }
}
