package com.example.agent.payload;

import java.util.List;

public record Answer(List<String> decisions, List<String> actionItems, String summary) {
}
