package com.example.myapplication.data;  // ИСПРАВЛЕНО

import java.io.Serializable;
import java.util.List;

public class App implements Serializable {
    private int id;
    private String name;
    private String description;
    private String category;
    private String developer;
    private String ageRating;
    private int iconResId;
    private List<Integer> screenshotResIds;

    public App(int id, String name, String description, String category,
               String developer, String ageRating, int iconResId,
               List<Integer> screenshotResIds) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.developer = developer;
        this.ageRating = ageRating;
        this.iconResId = iconResId;
        this.screenshotResIds = screenshotResIds;
    }

    // Геттеры
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getDeveloper() { return developer; }
    public String getAgeRating() { return ageRating; }
    public int getIconResId() { return iconResId; }
    public List<Integer> getScreenshotResIds() { return screenshotResIds; }
}