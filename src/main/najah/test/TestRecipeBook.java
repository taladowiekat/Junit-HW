package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;

@DisplayName("RecipeBook Tests")
public class TestRecipeBook {

    private RecipeBook recipeBook;
    private Recipe recipe1;
    private Recipe recipe2;

    @BeforeEach
    void setUp() throws Exception {
        recipeBook = new RecipeBook();

        recipe1 = new Recipe();
        recipe1.setName("Latte");
        recipe1.setPrice("10");
        recipe1.setAmtCoffee("2");
        recipe1.setAmtMilk("1");
        recipe1.setAmtSugar("1");
        recipe1.setAmtChocolate("0");

        recipe2 = new Recipe();
        recipe2.setName("Mocha");
        recipe2.setPrice("15");
        recipe2.setAmtCoffee("2");
        recipe2.setAmtMilk("1");
        recipe2.setAmtSugar("1");
        recipe2.setAmtChocolate("1");
    }

    @Test
    @DisplayName("getRecipes should return array of size 4")
    void testGetRecipes() {
        Recipe[] recipes = recipeBook.getRecipes();

        assertNotNull(recipes);
        assertEquals(4, recipes.length);
    }

    @Test
    @DisplayName("addRecipe should add recipe successfully")
    void testAddRecipeValid() {
        boolean added = recipeBook.addRecipe(recipe1);

        assertTrue(added);
        assertEquals("Latte", recipeBook.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("addRecipe should not add duplicate recipe")
    void testAddDuplicateRecipe() {
        recipeBook.addRecipe(recipe1);
        boolean addedAgain = recipeBook.addRecipe(recipe1);

        assertFalse(addedAgain);
        assertEquals("Latte", recipeBook.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("addRecipe should fail when recipe book is full")
    void testAddRecipeWhenFull() throws Exception {
        Recipe r3 = new Recipe();
        r3.setName("Espresso");

        Recipe r4 = new Recipe();
        r4.setName("Cappuccino");

        Recipe r5 = new Recipe();
        r5.setName("Americano");

        assertTrue(recipeBook.addRecipe(recipe1));
        assertTrue(recipeBook.addRecipe(recipe2));
        assertTrue(recipeBook.addRecipe(r3));
        assertTrue(recipeBook.addRecipe(r4));

        boolean added = recipeBook.addRecipe(r5);

        assertFalse(added);
        assertEquals(4, recipeBook.getRecipes().length);
    }

    @Test
    @DisplayName("deleteRecipe should return recipe name when recipe exists")
    void testDeleteRecipeValid() {
        recipeBook.addRecipe(recipe1);

        String deletedName = recipeBook.deleteRecipe(0);

        assertEquals("Latte", deletedName);
        assertNotNull(recipeBook.getRecipes()[0]);
    }

    @Test
    @DisplayName("deleteRecipe should return null when slot is empty")
    void testDeleteRecipeEmptySlot() {
        String deletedName = recipeBook.deleteRecipe(0);

        assertNull(deletedName);
    }

    @Test
    @DisplayName("deleteRecipe should throw exception for invalid index")
    void testDeleteRecipeInvalidIndex() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> recipeBook.deleteRecipe(10));
    }

    @Test
    @DisplayName("editRecipe should return old recipe name when recipe exists")
    void testEditRecipeValid() {
        recipeBook.addRecipe(recipe1);

        String oldName = recipeBook.editRecipe(0, recipe2);

        assertEquals("Latte", oldName);
        assertEquals("", recipeBook.getRecipes()[0].getName());
    }

    @Test
    @DisplayName("editRecipe should return null when slot is empty")
    void testEditRecipeEmptySlot() {
        String result = recipeBook.editRecipe(0, recipe2);

        assertNull(result);
    }

    @Test
    @DisplayName("editRecipe should throw exception for invalid index")
    void testEditRecipeInvalidIndex() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> recipeBook.editRecipe(9, recipe2));
    }

    @Test
    @DisplayName("getRecipes should finish within timeout")
    void testTimeout() {
        assertTimeout(Duration.ofSeconds(1), () -> {
            Recipe[] recipes = recipeBook.getRecipes();
            assertEquals(4, recipes.length);
        });
    }
}