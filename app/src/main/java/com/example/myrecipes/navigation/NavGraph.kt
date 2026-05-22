package com.example.myrecipes.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.myrecipes.screens.AddRecipeScreen
import com.example.myrecipes.screens.DetailsRecipeScreen
import com.example.myrecipes.screens.RecipesListScreen
import com.example.myrecipes.viewmodel.RecipeViewModel

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    val viewModel: RecipeViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {

        composable("list") {

            RecipesListScreen(
                navController,
                viewModel
            )
        }

        composable("add") {

            AddRecipeScreen(
                navController,
                viewModel
            )
        }

        composable(
            route = "details/{recipeId}",

            arguments = listOf(
                navArgument("recipeId") {
                    type = NavType.IntType
                }
            )

        ) { backStackEntry ->

            val recipeId =
                backStackEntry.arguments?.getInt("recipeId") ?: 0

            DetailsRecipeScreen(
                navController,
                viewModel,
                recipeId
            )
        }
    }
}