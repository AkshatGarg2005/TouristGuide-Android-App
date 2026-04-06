package com.example.touristguide;

public class TouristSpot {
    private String name;
    private String category;
    private String shortDescription;
    private String rating;

    public TouristSpot(String name, String category, String shortDescription, String rating) {
        this.name = name;
        this.category = category;
        this.shortDescription = shortDescription;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }
}