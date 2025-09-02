package com.example.myapplication.data.local.entities
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.myapplication.data.model.Recipe

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val imageUrl: String,
    val ingredients: String, // JSON string
    val instructions: String, // JSON string
    val prepTime: Int,
    val cookTime: Int,
    val servings: Int,
    val difficulty: String,
    val cuisine: String,
    val tags: String, // JSON string
    val nutrition: String, // JSON string
    val rating: Double,
    val reviews: Int,
    val createdAt: Long,
    val isFavorite: Boolean
) {
    fun toDomain(): Recipe = Recipe(
        id = id,
        title = title,
        description = description,
        imageUrl = imageUrl,
        ingredients = emptyList(), // Parse from JSON
        instructions = emptyList(), // Parse from JSON
        prepTime = prepTime,
        cookTime = cookTime,
        servings = servings,
        difficulty = difficulty,
        cuisine = cuisine,
        tags = emptyList(), // Parse from JSON
        nutrition = com.example.myapplication.data.model.NutritionInfo(), // Parse from JSON
        rating = rating,
        reviews = reviews,
        createdAt = createdAt,
        isFavorite = isFavorite
    )
}

fun Recipe.toEntity(): RecipeEntity = RecipeEntity(
    id = id,
    title = title,
    description = description,
    imageUrl = imageUrl,
    ingredients = "", // Convert to JSON
    instructions = "", // Convert to JSON
    prepTime = prepTime,
    cookTime = cookTime,
    servings = servings,
    difficulty = difficulty,
    cuisine = cuisine,
    tags = "", // Convert to JSON
    nutrition = "", // Convert to JSON
    rating = rating,
    reviews = reviews,
    createdAt = createdAt,
    isFavorite = isFavorite
)