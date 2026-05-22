package com.example.myrecipes.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class RecipeEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String,
    val ingredients: String,
    val instructions: String,
    val cookingTime: Int,
    val difficulty: String
)