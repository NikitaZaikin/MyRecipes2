package com.example.myrecipes.data.repository

import com.example.myrecipes.data.local.RecipeDao
import com.example.myrecipes.data.local.RecipeEntity

class RecipeRepository(
    private val recipeDao: RecipeDao
) {

    val recipes = recipeDao.getAllRecipes()

    fun getRecipeById(id: Int) =
        recipeDao.getRecipeById(id)

    suspend fun addRecipe(recipe: RecipeEntity) {
        recipeDao.insertRecipe(recipe)
    }

    suspend fun updateRecipe(recipe: RecipeEntity) {
        recipeDao.updateRecipe(recipe)
    }

    suspend fun deleteRecipe(recipe: RecipeEntity) {
        recipeDao.deleteRecipe(recipe)
    }
}