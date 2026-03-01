package com.example.agent.payload;

import java.util.List;

public record Answer(List<String> decisions, List<ActionItem> actionItems, String summary) {
}
