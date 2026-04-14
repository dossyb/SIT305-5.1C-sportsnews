package com.example.a51sportsnewsfeedapp.model;

public class Story {

    private final String id;
    private final String title;
    private final String description;
    private final String category;
    private final int imageResId;
    private final boolean featured;

    public Story(String id, String title, String description, String category, int imageResId, boolean featured) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.imageResId = imageResId;
        this.featured = featured;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public int getImageResId() {
        return imageResId;
    }

    public boolean isFeatured() {
        return featured;
    }
}

