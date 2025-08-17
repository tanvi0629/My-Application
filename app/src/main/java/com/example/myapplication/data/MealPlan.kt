package com.example.myapplication.data


import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MealPlan(
    val id: String = "",
    val userId: String = "",
    val targetCalories: Int = 0,
    val targetProtein: Float = 0f,
    val isVeg: Boolean = false,
    val isNonVeg: Boolean = false,
    val meals: List<Meal> = emptyList(),
    val weeklyPlan: Map<String, List<Meal>> = emptyMap()
) : Parcelable

@Parcelize
data class Meal(
    val name: String = "",
    val calories: Int = 0,
    val protein: Float = 0f,
    val carbs: Float = 0f,
    val fat: Float = 0f,
    val ingredients: List<String> = emptyList(),
    val instructions: String = "",
    val mealType: String = ""
) : Parcelable