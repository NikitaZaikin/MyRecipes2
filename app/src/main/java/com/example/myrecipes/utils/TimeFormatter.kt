package com.example.myrecipes.utils

fun formatCookingTime(minutes: Int): String {

    val hours = minutes / 60
    val mins = minutes % 60

    return when {
        hours > 0 && mins > 0 -> "${hours} год ${mins} хв"
        hours > 0 -> "${hours} год"
        else -> "${mins} хв"
    }
}