package com.recipe.app.controller;

import com.recipe.app.exception.APIResposne;
import com.recipe.app.model.Recipe;
import com.recipe.app.repository.RecipeRepository;
import com.recipe.app.service.RecipeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    @Autowired
    private RecipeRepository recipeRepository;
    @Autowired
    private RecipeService recipeService;

    public RecipeController(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @PostMapping("")
    public ResponseEntity<Recipe> addRecipe(@Valid @RequestBody Recipe recipe) {

        Recipe addedRecipe = recipeService.addRecipe(recipe);
        return ResponseEntity.status(201).body(addedRecipe);
    }

    @GetMapping()
    public ResponseEntity<Map<String, Object>> getAllRecipes(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String rating
            ) {

        List<Recipe> recipes = new ArrayList<>();

        if(category== null && rating ==null)
            recipes = recipeService.getAllRecipes();
        else if(category!=null && rating==null)
            recipes = recipeService.getAllRecipesByCategory(category);
        else if( rating!=null && category==null)
            recipes = recipeService.getAllRecipesByRating(rating);
        else
            recipes = recipeService.getAllRecipesByRatingAndCategory(rating, category);

        Map<String, Object> resp = new HashMap<>();
        resp.put("message", "All Recipes");
        resp.put("count", recipes.size());
        resp.put("recipes", recipes);
        resp.put("status", true);

        return ResponseEntity.status(200).body(resp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recipe> getRecipeById(@PathVariable Long id) {
        Recipe recipe = recipeService.getRecipeById(id);
        return ResponseEntity.status(200).body(recipe);
    }
}