package com.example.myrecipes.model

data class Recipe(
    val id: Int,
    var title: String,
    var ingredients: String,
    var instructions: String,
    var cookingTime: Int,
    var difficulty: String
)