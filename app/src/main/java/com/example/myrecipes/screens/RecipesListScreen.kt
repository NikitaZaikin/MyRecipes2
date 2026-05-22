package com.example.myrecipes.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myrecipes.utils.formatCookingTime
import com.example.myrecipes.viewmodel.RecipeViewModel

@Composable
fun RecipesListScreen(
    navController: NavController,
    viewModel: RecipeViewModel
) {

    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1E1E2E),
            Color(0xFF2A2A40)
        )
    )

    Scaffold(

        containerColor = Color.Transparent,

        floatingActionButton = {

            FloatingActionButton(
                onClick = {
                    navController.navigate("add")
                },
                containerColor = Color(0xFF7C4DFF)
            ) {

                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add"
                )
            }
        }

    ) { paddingValues ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .background(gradient)
                .padding(paddingValues)
                .padding(16.dp)

        ) {

            Text(
                text = "Мої рецепти",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))
            val recipes by viewModel.recipes.collectAsState()

            LazyColumn {
                items(recipes) { recipe ->

                    Card(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 14.dp)
                            .clip(MaterialTheme.shapes.large)
                            .clickable {

                                navController.navigate(
                                    "details/${recipe.id}"
                                )
                            },

                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF31314A)
                        ),

                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 8.dp
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {

                            Text(
                                text = recipe.title,
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Icon(
                                    imageVector = Icons.Default.AccessTime,
                                    contentDescription = null,
                                    tint = Color(0xFFB39DDB)
                                )

                                Spacer(
                                    modifier = Modifier.width(6.dp)
                                )

                                Text(
                                    text = formatCookingTime(recipe.cookingTime),
                                    color = Color.LightGray
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Text(
                                text = recipe.difficulty,
                                color = Color(0xFFCE93D8)
                            )
                        }
                    }
                }
            }
        }
    }
}