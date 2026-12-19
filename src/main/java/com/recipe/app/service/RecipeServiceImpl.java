package com.recipe.app.service;

import com.recipe.app.exception.APIException;
import com.recipe.app.model.Recipe;
import com.recipe.app.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeServiceImpl implements RecipeService{
    @Autowired
    private RecipeRepository recipeRepository;
    @Override
    public Recipe addRecipe(Recipe recipe) {

        if(recipe== null){
            throw new APIException("Empty Recipe.");
        }
        Recipe recipefromDB = recipeRepository.findRecipeByTitle(recipe.getTitle());
        if(recipefromDB != null){
            throw new APIException("Recipe with the title "+ recipe.getTitle()+ " already exists.");
        }

        Recipe savedRecipe = recipeRepository.save(recipe);

        return savedRecipe;
    }

    @Override
    public List<Recipe> getAllRecipes() {
        List<Recipe> recipes = recipeRepository.findAll();

        if (recipes.isEmpty()){
            throw new APIException("No recipe found");
        }

        return recipes;

    }

    @Override
    public List<Recipe> getAllRecipesByCategory(String category) {

        List<Recipe> recipes = recipeRepository.findRecipesByCategory(category).orElseThrow(
                ()-> new APIException("No recipe found with category "+ category)
        );
        return recipes;
    }

    @Override
    public List<Recipe> getAllRecipesByRating(String rating) {
        List<Recipe> recipes = recipeRepository.findRecipesByRating(rating).orElseThrow(
                ()-> new APIException("No recipe found with rating "+ rating)
        );
        return recipes;
    }

    @Override
    public List<Recipe> getAllRecipesByRatingAndCategory(String rating, String category) {
        List<Recipe> recipes = recipeRepository.findRecipesByCategoryAndRating(category, rating).orElseThrow(
                ()-> new APIException("No recipe found with rating "+ rating + " and category "+ category)
        );
        return recipes;
    }

    @Override
    public Recipe getRecipeById(Long id) {
        Recipe recipe = recipeRepository.findById(id).orElseThrow(
                ()-> new APIException("No Recipe found with id "+id)
        );

        return recipe;
    }
}
