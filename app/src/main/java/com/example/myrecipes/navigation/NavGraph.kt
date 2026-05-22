package com.example.myrecipes.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myrecipes.data.local.DatabaseProvider
import com.example.myrecipes.data.repository.RecipeRepository
import com.example.myrecipes.screens.AddRecipeScreen
import com.example.myrecipes.screens.DetailsRecipeScreen
import com.example.myrecipes.screens.EditRecipeScreen
import com.example.myrecipes.screens.RecipesListScreen
import com.example.myrecipes.viewmodel.RecipeViewModel
import com.example.myrecipes.viewmodel.RecipeViewModelFactory

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    val context = LocalContext.current

    val database = DatabaseProvider.getDatabase(context)

    val repository = RecipeRepository(
        database.recipeDao()
    )

    val viewModel: RecipeViewModel = viewModel(
        factory = RecipeViewModelFactory(repository)
    )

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

        composable(
            route = "edit/{recipeId}",
            arguments = listOf(
                navArgument("recipeId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val recipeId =
                backStackEntry.arguments?.getInt("recipeId") ?: 0

            EditRecipeScreen(
                navController,
                viewModel,
                recipeId
            )
        }
    }
}