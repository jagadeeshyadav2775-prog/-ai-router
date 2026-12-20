package com.example.toolrouter;

public class Tool {

    private String name;
    private String url;
    private String bestFor;

    private int strength; // 1 to 5
    private int popularity; // 1 to 5

    private double score; // calculated dynamically

    public Tool(String name,
            String url,
            String bestFor,
            int strength,
            int popularity) {

        this.name = name;
        this.url = url;
        this.bestFor = bestFor;
        this.strength = strength;
        this.popularity = popularity;
    }

    // Getters

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }

    public String getBestFor() {
        return bestFor;
    }

    public int getStrength() {
        return strength;
    }

    public int getPopularity() {
        return popularity;
    }

    public double getScore() {
        return score;
    }

    // Setter for dynamic ranking score

    public void setScore(double score) {
        this.score = score;
    }
}
