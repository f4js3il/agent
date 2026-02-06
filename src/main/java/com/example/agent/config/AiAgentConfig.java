package com.example.agent.config;


import org.springaicommunity.agent.tools.task.TaskToolCallbackProvider;
import org.springaicommunity.agent.tools.task.subagent.SubagentReference;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;


@Configuration
public class AiAgentConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) throws IOException {

        // Create SubagentReferences directly with classpath: URIs (uri, kind, metadata)
        List<SubagentReference> subagentRefs = Arrays.asList(
                new SubagentReference("classpath:agents/action-item-extractor.md", "CLAUDE", null),
                new SubagentReference("classpath:agents/decision-extractor.md", "CLAUDE", null),
                new SubagentReference("classpath:agents/summary-writer.md", "CLAUDE",null)
        );

        var taskTools = TaskToolCallbackProvider.builder()
                .chatClientBuilder("default", chatClientBuilder)
//                        .defaultAdvisors(new MyLoggingAdvisor(0, "[TASK]")))
                .subagentReferences(subagentRefs)
                .build();

        return chatClientBuilder
                .defaultToolCallbacks(taskTools)
                .build();
    }
}
