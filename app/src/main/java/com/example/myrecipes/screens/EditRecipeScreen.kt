package com.example.myrecipes.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myrecipes.data.local.RecipeEntity
import com.example.myrecipes.viewmodel.RecipeViewModel

@Composable
fun EditRecipeScreen(
    navController: NavController,
    viewModel: RecipeViewModel,
    recipeId: Int
) {

    val recipe by viewModel
        .getRecipeById(recipeId)
        .collectAsState(initial = null)

    if (recipe == null) {

        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            Text(
                text = "Рецепт не знайдено",
                modifier = Modifier.padding(16.dp)
            )
        }

        return
    }

    var title by remember {
        mutableStateOf(recipe!!.title)
    }

    var ingredients by remember {
        mutableStateOf(recipe!!.ingredients)
    }

    var instructions by remember {
        mutableStateOf(recipe!!.instructions)
    }

    var difficulty by remember {
        mutableStateOf(recipe!!.difficulty)
    }

    var hours by remember {
        mutableStateOf(
            (recipe!!.cookingTime / 60).toString()
        )
    }

    var minutes by remember {
        mutableStateOf(
            (recipe!!.cookingTime % 60).toString()
        )
    }

    var errorText by remember {
        mutableStateOf("")
    }

    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1E1E2E),
            Color(0xFF2A2A40)
        )
    )

    val fieldColors = OutlinedTextFieldDefaults.colors(

        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,

        focusedBorderColor = Color(0xFF7C4DFF),
        unfocusedBorderColor = Color.Gray,

        focusedLabelColor = Color(0xFFB39DDB),
        unfocusedLabelColor = Color.LightGray,

        cursorColor = Color.White
    )

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)

    ) {

        Text(
            text = "Редагування рецепта",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = title,
            onValueChange = {
                title = it
            },
            label = {
                Text("Назва")
            },
            modifier = Modifier.fillMaxWidth(),
            colors = fieldColors
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = ingredients,
            onValueChange = {
                ingredients = it
            },
            label = {
                Text("Інгредієнти")
            },
            modifier = Modifier.fillMaxWidth(),
            colors = fieldColors
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = instructions,
            onValueChange = {
                instructions = it
            },
            label = {
                Text("Інструкції")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp),
            colors = fieldColors
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            OutlinedTextField(

                value = hours,

                onValueChange = {

                    if (it.all { char -> char.isDigit() }) {
                        hours = it
                    }
                },

                label = {
                    Text("Години")
                },

                modifier = Modifier.weight(1f),

                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),

                colors = fieldColors
            )

            OutlinedTextField(

                value = minutes,

                onValueChange = {

                    if (it.all { char -> char.isDigit() }) {
                        minutes = it
                    }
                },

                label = {
                    Text("Хвилини")
                },

                modifier = Modifier.weight(1f),

                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),

                colors = fieldColors
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = difficulty,
            onValueChange = {
                difficulty = it
            },
            label = {
                Text("Складність")
            },
            modifier = Modifier.fillMaxWidth(),
            colors = fieldColors
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (errorText.isNotEmpty()) {

            Text(
                text = errorText,
                color = Color.Red
            )

            Spacer(modifier = Modifier.height(10.dp))
        }

        Button(

            onClick = {

                val totalMinutes =
                    (hours.toIntOrNull() ?: 0) * 60 +
                            (minutes.toIntOrNull() ?: 0)

                when {

                    title.isBlank() -> {
                        errorText = "Введіть назву рецепта"
                    }

                    ingredients.isBlank() -> {
                        errorText = "Введіть інгредієнти"
                    }

                    instructions.isBlank() -> {
                        errorText = "Введіть інструкції"
                    }

                    totalMinutes <= 0 -> {
                        errorText = "Введіть час приготування"
                    }

                    else -> {

                        val updatedRecipe = RecipeEntity(
                            id = recipe!!.id,
                            title = title,
                            ingredients = ingredients,
                            instructions = instructions,
                            cookingTime = totalMinutes,
                            difficulty = difficulty
                        )

                        viewModel.updateRecipe(updatedRecipe)

                        navController.popBackStack()
                    }
                }
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF7C4DFF)
            )

        ) {

            Text("Зберегти зміни")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(

            onClick = {
                navController.popBackStack()
            },

            modifier = Modifier.fillMaxWidth()

        ) {

            Text("Скасувати")
        }
    }
}