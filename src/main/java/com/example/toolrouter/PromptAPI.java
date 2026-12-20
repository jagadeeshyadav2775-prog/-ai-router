package com.example.toolrouter;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin
public class PromptAPI {

    @PostMapping("/analyze")
    public ToolResponse analyzePrompt(@RequestBody String prompt) {

        // Step 1: Detect category
        String category = TaskRouter.detectTask(prompt);

        // Step 2: Get tools for that category
        List<Tool> tools = ToolDatabase.getToolsByCategory(category);

        // Step 3: Rank tools
        List<Tool> rankedTools = RankingService.rankTools(prompt, tools);

        // Step 4: Calculate confidence
        double confidence = 0;

        if (!rankedTools.isEmpty()) {
            confidence = Math.min(
                    rankedTools.get(0).getScore() / 5.0 * 100,
                    100);
        }

        // Step 5: Return response
        return new ToolResponse(
                category,
                rankedTools,
                confidence);
    }
}
