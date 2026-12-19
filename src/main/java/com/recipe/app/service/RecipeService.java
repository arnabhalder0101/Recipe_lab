package com.recipe.app.service;

import com.recipe.app.model.Recipe;

import java.util.List;

public interface RecipeService {
    Recipe addRecipe(Recipe recipe);

    List<Recipe> getAllRecipes();

    List<Recipe> getAllRecipesByCategory(String category);

    List<Recipe> getAllRecipesByRating(String rating);

    List<Recipe> getAllRecipesByRatingAndCategory(String rating, String category);

    Recipe getRecipeById(Long id);
}
