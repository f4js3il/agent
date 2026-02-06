package com.example.agent.config;


import org.springaicommunity.agent.tools.task.TaskToolCallbackProvider;
import org.springaicommunity.agent.tools.task.subagent.claude.ClaudeSubagentReferences;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


@Configuration
public class AiAgentConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) throws IOException {

        var taskTools = TaskToolCallbackProvider.builder()
                .chatClientBuilder("default", chatClientBuilder)
                .subagentReferences(
                        ClaudeSubagentReferences.fromRootDirectory("C:/SpringBoot/agent/agents"))
                .build();

        return chatClientBuilder
                .defaultToolCallbacks(taskTools)
                .build();
    }
}
