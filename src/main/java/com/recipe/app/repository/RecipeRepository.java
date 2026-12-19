package com.recipe.app.repository;

import com.recipe.app.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    @Query("Select r from Recipe r where r.title =?1")
    Recipe findRecipeByTitle(String title);

    @Query("Select r from Recipe r where r.category =?1")
    Optional<List<Recipe>> findRecipesByCategory(String category);

    @Query("Select r from Recipe r where r.rating =?1")
    Optional<List<Recipe>> findRecipesByRating(String rating);

    @Query("Select r from Recipe r where r.category =?1 and r.rating =?2")
    Optional<List<Recipe>> findRecipesByCategoryAndRating(String category, String rating);
}