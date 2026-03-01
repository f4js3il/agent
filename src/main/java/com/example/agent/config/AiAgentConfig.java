package com.example.agent.config;


import org.springaicommunity.agent.tools.*;
import org.springaicommunity.agent.tools.task.TaskTool;
import org.springaicommunity.agent.tools.task.TaskToolCallbackProvider;

import org.springaicommunity.agent.tools.task.subagent.claude.ClaudeSubagentReferences;
import org.springaicommunity.agent.utils.AgentEnvironment;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


import java.io.IOException;


@Configuration
public class AiAgentConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) throws IOException {
        ChatClient chatClient = chatClientBuilder.build();

        chatClient.mutate()
                // System prompt with environment context
                .defaultSystem(p -> p.text("You are a helpful AI assistant specialized in orchestrating multiple agent tasks. " +
                        "When given a request that requires multiple subagents or complex tasks, use the TaskTool to invoke them. " +
                        "Always respond with properly formatted output - typically JSON when processing structured data. " +
                        "Use available tools to complete tasks accurately. Never output incomplete or malformed responses.")
                        .param(AgentEnvironment.ENVIRONMENT_INFO_KEY, AgentEnvironment.info())
                        .param(AgentEnvironment.GIT_STATUS_KEY, AgentEnvironment.gitStatus()))

                // Core Tools
                .defaultTools(
                        ShellTools.builder().build(),
                        FileSystemTools.builder().build(),
                        GrepTool.builder().build(),
                        GlobTool.builder().build(),
                        SmartWebFetchTool.builder(chatClient).build())

                // Sub-Agents - Register the callback provider for TaskTool
                .defaultToolCallbacks(TaskToolCallbackProvider.builder()
                        .chatClientBuilder("default", chatClientBuilder.clone())
                        .subagentReferences(ClaudeSubagentReferences.fromRootDirectory(".claude/agents"))
                        .build())
                .build();

        return chatClient;
    }
}
