package com.example.myrecipes.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myrecipes.utils.formatCookingTime
import com.example.myrecipes.viewmodel.RecipeViewModel

@Composable
fun DetailsRecipeScreen(
    navController: NavController,
    viewModel: RecipeViewModel,
    recipeId: Int
) {

    val recipe by viewModel
        .getRecipeById(recipeId)
        .collectAsState(initial = null)

    recipe?.let {

        val gradient = Brush.verticalGradient(
            colors = listOf(
                Color(0xFF1E1E2E),
                Color(0xFF2A2A40)
            )
        )

        Column(

            modifier = Modifier
                .fillMaxSize()
                .background(gradient)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)

        ) {

            Text(
                text = it.title,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF31314A)
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Інгредієнти",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = it.ingredients,
                        color = Color.LightGray
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF31314A)
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Інструкції",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = it.instructions,
                        color = Color.LightGray
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Час: ${formatCookingTime(it.cookingTime)}",
                color = Color.White
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Складність: ${it.difficulty}",
                color = Color(0xFFCE93D8)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(

                onClick = {

                    viewModel.deleteRecipe(it)

                    navController.popBackStack()
                },

                modifier = Modifier.fillMaxWidth(),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE53935)
                )

            ) {

                Text("Видалити")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(

                onClick = {

                    navController.navigate(
                        "edit/${it.id}"
                    )
                },

                modifier = Modifier.fillMaxWidth(),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7C4DFF)
                )

            ) {

                Text("Редагувати")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(

                onClick = {
                    navController.popBackStack()
                },

                modifier = Modifier.fillMaxWidth()

            ) {

                Text("Назад")
            }
        }
    } ?: run {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {

            Text(
                text = "Рецепт не знайдено",
                color = Color.White
            )
        }
    }
}