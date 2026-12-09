package com.example.aplikasifoodgallery;

import com.example.aplikasifoodgallery.data.RecipeRepository;
import com.example.aplikasifoodgallery.model.Recipe;

import org.junit.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertEquals;

/**
 * Unit test lokal untuk memverifikasi kelengkapan data dan konsistensi RecipeRepository.
 */
public class ExampleUnitTest {

    @Test
    public void repository_containsTwelveValidRecipesAcrossThreeCategories() {
        List<Recipe> recipes = RecipeRepository.getRecipes();
        assertEquals(12, recipes.size());

        Set<Integer> uniqueIds = new HashSet<>();
        Set<Integer> uniqueHeights = new HashSet<>();
        Set<String> categories = new HashSet<>();

        for (Recipe recipe : recipes) {
            assertTrue("ID harus unik", uniqueIds.add(recipe.getId()));
            assertNotNull(recipe.getTitle());
            assertFalse(recipe.getTitle().trim().isEmpty());
            assertNotNull(recipe.getAuthor());
            assertFalse(recipe.getAuthor().trim().isEmpty());
            assertNotNull(recipe.getCategory());
            assertFalse(recipe.getIngredients().isEmpty());
            assertFalse(recipe.getSteps().isEmpty());
            assertTrue(recipe.getImageResId() != 0);
            assertTrue(recipe.getImageHeightDp() >= 150);

            uniqueHeights.add(recipe.getImageHeightDp());
            categories.add(recipe.getCategory());
        }

        assertTrue("Tinggi kartu harus bervariasi untuk Staggered Grid", uniqueHeights.size() >= 4);
        assertTrue(categories.contains(RecipeRepository.CATEGORY_NUSANTARA));
        assertTrue(categories.contains(RecipeRepository.CATEGORY_SARAPAN));
        assertTrue(categories.contains(RecipeRepository.CATEGORY_INTERNASIONAL));
    }
}
