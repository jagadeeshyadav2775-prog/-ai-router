package com.example.toolrouter;

import java.util.*;

public class ToolDatabase {

    private static final Map<String, List<Tool>> toolRegistry = new HashMap<>();

    static {

        // 🖼 IMAGE GENERATION
        toolRegistry.put("IMAGE_GENERATION", Arrays.asList(
                new Tool("Midjourney",
                        "https://www.midjourney.com/",
                        "Best artistic quality images",
                        5, 5),

                new Tool("DALL·E",
                        "https://openai.com/dall-e",
                        "Balanced realism and creativity",
                        5, 5),

                new Tool("Adobe Firefly",
                        "https://www.adobe.com/products/firefly.html",
                        "Commercial safe professional design",
                        4, 4),

                new Tool("Leonardo AI",
                        "https://leonardo.ai/",
                        "Game assets and creative art",
                        4, 4),

                new Tool("Playground AI",
                        "https://playgroundai.com/",
                        "Free experimentation",
                        3, 3)));

        // 🎨 LOGO DESIGN
        toolRegistry.put("LOGO_DESIGN", Arrays.asList(
                new Tool("Canva",
                        "https://www.canva.com/",
                        "Beginner friendly logo design",
                        5, 5),

                new Tool("Looka",
                        "https://looka.com/",
                        "AI branding focused logos",
                        4, 4),

                new Tool("Brandmark",
                        "https://brandmark.io/",
                        "Minimal logo generation",
                        3, 3),

                new Tool("Adobe Express",
                        "https://www.adobe.com/express/",
                        "Quick social branding",
                        4, 4)));

        // 💻 CODING
        toolRegistry.put("CODING", Arrays.asList(
                new Tool("ChatGPT",
                        "https://chat.openai.com/",
                        "General coding and debugging",
                        5, 5),

                new Tool("GitHub Copilot",
                        "https://github.com/features/copilot",
                        "IDE real-time coding",
                        5, 5),

                new Tool("Claude",
                        "https://claude.ai/",
                        "Large codebase analysis",
                        4, 5),

                new Tool("Gemini",
                        "https://gemini.google.com/",
                        "Structured coding explanations",
                        4, 5),

                new Tool("Codeium",
                        "https://codeium.com/",
                        "Free coding assistant",
                        3, 4)));

        // 📚 RESEARCH
        toolRegistry.put("RESEARCH", Arrays.asList(
                new Tool("Perplexity AI",
                        "https://www.perplexity.ai/",
                        "Research with citations",
                        5, 5),

                new Tool("ChatGPT",
                        "https://chat.openai.com/",
                        "Concept explanations",
                        4, 5),

                new Tool("Claude",
                        "https://claude.ai/",
                        "Long document analysis",
                        4, 5),

                new Tool("Elicit",
                        "https://elicit.org/",
                        "Academic research support",
                        4, 4)));

        // 🎬 VIDEO
        toolRegistry.put("VIDEO", Arrays.asList(
                new Tool("Runway",
                        "https://runwayml.com/",
                        "Advanced AI video editing",
                        5, 5),

                new Tool("Pictory",
                        "https://pictory.ai/",
                        "Script to video conversion",
                        4, 4),

                new Tool("InVideo",
                        "https://invideo.io/",
                        "Marketing videos",
                        4, 4),

                new Tool("Synthesia",
                        "https://www.synthesia.io/",
                        "AI avatar video",
                        5, 5),

                new Tool("Kaiber",
                        "https://kaiber.ai/",
                        "Creative music videos",
                        3, 3)));

        // 📄 PDF
        toolRegistry.put("PDF", Arrays.asList(
                new Tool("ChatPDF",
                        "https://www.chatpdf.com/",
                        "Ask questions on PDFs",
                        4, 4),

                new Tool("Adobe Acrobat AI",
                        "https://www.adobe.com/acrobat/ai-assistant.html",
                        "Professional PDF editing",
                        5, 5),

                new Tool("Smallpdf",
                        "https://smallpdf.com/",
                        "Quick PDF tools",
                        3, 4),

                new Tool("Humata",
                        "https://www.humata.ai/",
                        "AI document analysis",
                        4, 4)));

        // 🎤 VOICE
        toolRegistry.put("VOICE", Arrays.asList(
                new Tool("ElevenLabs",
                        "https://elevenlabs.io/",
                        "Realistic AI voice",
                        5, 5),

                new Tool("Murf AI",
                        "https://murf.ai/",
                        "Professional voiceover",
                        4, 4),

                new Tool("PlayHT",
                        "https://play.ht/",
                        "Text to speech",
                        4, 4),

                new Tool("Descript",
                        "https://www.descript.com/",
                        "Audio editing",
                        4, 4)));

        // 📊 PRESENTATION
        toolRegistry.put("PRESENTATION", Arrays.asList(
                new Tool("Gamma",
                        "https://gamma.app/",
                        "Modern AI slides",
                        4, 4),

                new Tool("Tome",
                        "https://tome.app/",
                        "Storytelling slides",
                        4, 4),

                new Tool("Canva",
                        "https://www.canva.com/",
                        "Simple presentations",
                        5, 5),

                new Tool("Beautiful.ai",
                        "https://www.beautiful.ai/",
                        "Corporate slides",
                        4, 4)));

        // 📑 RESUME
        toolRegistry.put("RESUME", Arrays.asList(
                new Tool("Kickresume",
                        "https://www.kickresume.com/",
                        "AI resume builder",
                        4, 4),

                new Tool("Zety",
                        "https://zety.com/",
                        "Professional resume templates",
                        4, 4),

                new Tool("Resume.io",
                        "https://resume.io/",
                        "Quick resume creation",
                        4, 4)));

        // 📈 DATA
        toolRegistry.put("DATA", Arrays.asList(
                new Tool("ChatGPT",
                        "https://chat.openai.com/",
                        "Data explanation",
                        4, 5),

                new Tool("Claude",
                        "https://claude.ai/",
                        "Large dataset reasoning",
                        4, 5),

                new Tool("Julius AI",
                        "https://julius.ai/",
                        "Data analysis assistant",
                        4, 4),

                new Tool("Akkio",
                        "https://akkio.com/",
                        "AI data automation",
                        4, 4)));

        // 📱 SOCIAL MEDIA
        toolRegistry.put("SOCIAL_MEDIA", Arrays.asList(
                new Tool("Copy.ai",
                        "https://www.copy.ai/",
                        "Marketing copywriting",
                        4, 4),

                new Tool("Jasper",
                        "https://www.jasper.ai/",
                        "Brand voice writing",
                        4, 5),

                new Tool("Canva AI",
                        "https://www.canva.com/",
                        "Social post creation",
                        5, 5),

                new Tool("Writesonic",
                        "https://writesonic.com/",
                        "AI content writing",
                        4, 4)));
    }

    public static List<Tool> getToolsByCategory(String category) {
        return toolRegistry.getOrDefault(category,
                Collections.singletonList(
                        new Tool("ChatGPT",
                                "https://chat.openai.com/",
                                "General AI assistant",
                                5, 5)));
    }
}
