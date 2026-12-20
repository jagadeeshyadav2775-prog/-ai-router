package com.example.toolrouter;

import java.util.List;
import java.util.Collections;
import java.util.Comparator;

public class RankingService {

    public static List<Tool> rankTools(String prompt, List<Tool> tools) {

        prompt = prompt.toLowerCase();

        for (Tool tool : tools) {

            int taskMatchScore = calculateTaskMatch(prompt, tool);

            double finalScore = (taskMatchScore * 0.5) +
                    (tool.getStrength() * 0.3) +
                    (tool.getPopularity() * 0.2);

            tool.setScore(finalScore);
        }

        // Sort manually (safer than lambda)
        Collections.sort(tools, new Comparator<Tool>() {
            @Override
            public int compare(Tool t1, Tool t2) {
                return Double.compare(t2.getScore(), t1.getScore());
            }
        });

        return tools;
    }

    private static int calculateTaskMatch(String prompt, Tool tool) {

        int score = 0;

        String bestFor = tool.getBestFor().toLowerCase();

        if (prompt.contains("logo") && bestFor.contains("logo"))
            score += 3;

        if (prompt.contains("code") && bestFor.contains("code"))
            score += 3;

        if (prompt.contains("video") && bestFor.contains("video"))
            score += 3;

        if (prompt.contains("resume") && bestFor.contains("resume"))
            score += 3;

        if (prompt.contains("pdf") && bestFor.contains("pdf"))
            score += 3;

        if (prompt.contains("data") && bestFor.contains("data"))
            score += 3;

        if (prompt.contains("easy") || prompt.contains("quick"))
            score += 1;

        if (prompt.contains("professional") || prompt.contains("advanced"))
            score += 1;

        return Math.min(score, 5);
    }
}
