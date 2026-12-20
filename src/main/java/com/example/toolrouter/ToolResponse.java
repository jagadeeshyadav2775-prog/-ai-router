package com.example.toolrouter;

import java.util.List;

public class ToolResponse {

    private String category;
    private List<Tool> tools;
    private double confidence;

    public ToolResponse(String category,
            List<Tool> tools,
            double confidence) {

        this.category = category;
        this.tools = tools;
        this.confidence = confidence;
    }

    public String getCategory() {
        return category;
    }

    public List<Tool> getTools() {
        return tools;
    }

    public double getConfidence() {
        return confidence;
    }
}
