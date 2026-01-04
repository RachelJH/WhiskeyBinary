package com.example.whiskeybinary;

public class Whiskey {
    private String name;
    private Double rating;
    private int imageResource; // 이미지 리소스 ID
    private String description;
    private String whiskeyId;

    public Whiskey() {}
    public Whiskey(String name, Double rating, int imageResource, String description) {
        this.name = name;
        this.rating = rating;
        this.imageResource = imageResource;
        this.description = description;
    }
    public Whiskey(String name, Double rating, int imageResource, String description, String whiskeyId) {
        this.name = name;
        this.rating = rating;
        this.imageResource = imageResource;
        this.description = description;
        this.whiskeyId =whiskeyId;
    }

    public String getName() {
        return name;
    }

    public Double getRating() {
        return rating;
    }

    public int getImageResource() {
        return imageResource;
    }

    public String getDescription() {
        return description;
    }

    public String getWhiskeyId(){return  whiskeyId;}

}