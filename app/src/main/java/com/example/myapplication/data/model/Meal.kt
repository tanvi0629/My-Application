package com.example.myapplication.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Meal(
    val id: String = "",
    val date: Long = 0L,
    val type: MealType = MealType.BREAKFAST,
    val recipe: Recipe? = null,
    val recipeId: String = "",
    val calories: Int = 0,
    val isCompleted: Boolean = false,
    val notes: String = ""
) : Parcelable

enum class MealType {
    BREAKFAST, LUNCH, DINNER, SNACK
}