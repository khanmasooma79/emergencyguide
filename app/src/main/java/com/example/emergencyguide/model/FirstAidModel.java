package com.example.emergencyguide.model;

public class FirstAidModel {

    int image;
    String title;
    String description;

    public FirstAidModel(int image, String title, String description) {
        this.image = image;
        this.title = title;
        this.description = description;
    }

    public int getImage() {
        return image;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
}