package com.example.myrecipes.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.myrecipes.model.Recipe

class RecipeViewModel : ViewModel() {

    private var nextId = 1

    var recipes = mutableStateListOf<Recipe>()
        private set

    init {

        recipes.add(
            Recipe(
                id = nextId++,
                title = "Борщ",
                ingredients = "Буряк, картопля, м'ясо",
                instructions = "Варити 40 хв",
                cookingTime = 40,
                difficulty = "Середньо"
            )
        )
    }

    fun addRecipe(recipe: Recipe) {

        recipes.add(
            recipe.copy(id = nextId++)
        )
    }

    fun deleteRecipe(id: Int) {

        recipes.removeIf {
            it.id == id
        }
    }

    fun getRecipeById(id: Int): Recipe? {

        return recipes.find {
            it.id == id
        }
    }

    fun updateRecipe(updatedRecipe: Recipe) {

        val index = recipes.indexOfFirst {
            it.id == updatedRecipe.id
        }

        if (index != -1) {
            recipes[index] = updatedRecipe
        }
    }
}