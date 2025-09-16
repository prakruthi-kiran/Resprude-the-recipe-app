package com.example.resprude;

public class Recipe {

    private String name;        // The name of the recipe
    private String description; // A short description of the recipe
    private int imageResId;     // The image resource ID for the recipe image

    // Constructor to initialize the Recipe object
    public Recipe(String name, String description, int imageResId) {
        this.name = name;
        this.description = description;
        this.imageResId = imageResId;
    }

    // Getter method for recipe name
    public String getName() {
        return name;
    }

    // Setter method for recipe name
    public void setName(String name) {
        this.name = name;
    }

    // Getter method for recipe description
    public String getDescription() {
        return description;
    }

    // Setter method for recipe description
    public void setDescription(String description) {
        this.description = description;
    }

    // Getter method for image resource ID
    public int getImageResId() {
        return imageResId;
    }

    // Setter method for image resource ID
    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }
}
