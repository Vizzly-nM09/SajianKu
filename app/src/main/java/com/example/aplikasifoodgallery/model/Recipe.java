package com.example.aplikasifoodgallery.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Model data resep makanan lokal yang dapat dikirim antar Activity melalui Intent.
 */
public class Recipe implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int id;
    private final String title;
    private final String author;
    private final String category;
    private final String prepTime;
    private final String difficulty;
    private final int imageResId;
    private final int imageHeightDp;
    private final String description;
    private final List<String> ingredients;
    private final List<String> steps;

    public Recipe(
            int id,
            String title,
            String author,
            String category,
            String prepTime,
            String difficulty,
            int imageResId,
            int imageHeightDp,
            String description,
            List<String> ingredients,
            List<String> steps
    ) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.prepTime = prepTime;
        this.difficulty = difficulty;
        this.imageResId = imageResId;
        this.imageHeightDp = imageHeightDp;
        this.description = description;
        this.ingredients = ingredients == null
                ? Collections.emptyList()
                : Collections.unmodifiableList(new ArrayList<>(ingredients));
        this.steps = steps == null
                ? Collections.emptyList()
                : Collections.unmodifiableList(new ArrayList<>(steps));
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public String getPrepTime() {
        return prepTime;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public int getImageResId() {
        return imageResId;
    }

    public int getImageHeightDp() {
        return imageHeightDp;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public List<String> getSteps() {
        return steps;
    }
}

