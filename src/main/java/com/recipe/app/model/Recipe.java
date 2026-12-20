package com.recipe.app.model;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

@Entity
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Blank title not allowed")
    private String title;

    @NotBlank(message = "Blank category not allowed")
    private String category;

    @NotNull(message = "rating is between 1 to 5")
    @Min(value = 1 , message = "1 is the worst")
    @Max(value = 5, message = "5 is the best")
    private double rating;

    public Recipe() {}

    public Recipe(String title, String category, double rating) {
        this.title = title;
        this.category = category;
        this.rating = rating;
    }

    // --- getters and setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    @Override
    public String toString() {
        return "Recipe{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", rating=" + rating +
                '}';
    }
}