package com.example.myapplication.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Recipe(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val ingredients: List<Ingredient> = emptyList(),
    val instructions: List<String> = emptyList(),
    val prepTime: Int = 0,
    val cookTime: Int = 0,
    val servings: Int = 0,
    val difficulty: String = "easy",
    val cuisine: String = "",
    val tags: List<String> = emptyList(),
    val nutrition: NutritionInfo = NutritionInfo(),
    val rating: Double = 0.0,
    val reviews: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false
) : Parcelable

@Parcelize
data class Ingredient(
    val name: String = "",
    val amount: String = "",
    val unit: String =""
) : Parcelable