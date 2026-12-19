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
}
