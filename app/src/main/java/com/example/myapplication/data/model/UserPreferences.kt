package com.example.myapplication.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserPreferences(
    val dietaryRestrictions: List<String> = emptyList(),
    val allergies: List<String> = emptyList(),
    val cuisinePreferences: List<String> = emptyList(),
    val calorieGoal: Int = 2000,
    val mealsPerDay: Int = 3,
    val cookingSkillLevel: String = "beginner",
    val budgetRange: String = "medium",
    val mealPrepTime: Int = 30
) : Parcelable