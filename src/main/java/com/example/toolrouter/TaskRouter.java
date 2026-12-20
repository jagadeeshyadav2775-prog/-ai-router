package com.example.toolrouter;

import java.util.*;

public class TaskRouter {

        public static String detectTask(String prompt) {

                prompt = prompt.toLowerCase();

                Map<String, List<String>> categories = new HashMap<>();

                categories.put("IMAGE_GENERATION",
                                Arrays.asList("image", "art", "generate image", "photo", "picture"));

                categories.put("LOGO_DESIGN",
                                Arrays.asList("logo", "brand", "branding", "design logo"));

                categories.put("CODING",
                                Arrays.asList("code", "java", "python", "api", "backend", "frontend", "program"));

                categories.put("RESEARCH",
                                Arrays.asList("research", "summary", "explain", "article", "analysis"));

                categories.put("VIDEO",
                                Arrays.asList("video", "edit video", "movie", "cinematic"));

                categories.put("PDF",
                                Arrays.asList("pdf", "document", "doc", "file"));

                categories.put("VOICE",
                                Arrays.asList("voice", "speech", "audio", "text to speech"));

                categories.put("PRESENTATION",
                                Arrays.asList("presentation", "slides", "ppt"));

                categories.put("RESUME",
                                Arrays.asList("resume", "cv", "job application"));

                categories.put("DATA",
                                Arrays.asList("data", "analytics", "dataset", "excel"));

                categories.put("SOCIAL_MEDIA",
                                Arrays.asList("instagram", "caption", "linkedin post", "social media"));

                String bestCategory = "GENERAL";
                int maxScore = 0;

                for (String category : categories.keySet()) {

                        int score = 0;

                        for (String keyword : categories.get(category)) {
                                if (prompt.contains(keyword)) {
                                        score++;
                                }
                        }

                        if (score > maxScore) {
                                maxScore = score;
                                bestCategory = category;
                        }
                }

                return bestCategory;
        }
}