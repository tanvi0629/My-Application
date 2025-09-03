package com.example.myapplication.data.remote.dto

import com.example.myapplication.data.model.Ingredient
import com.example.myapplication.data.model.NutritionInfo
import com.example.myapplication.data.model.Recipe
import com.google.gson.annotations.SerializedName

data class RecipeDto(
    val id: String,
    val title: String,
    val image: String,
    val summary: String,
    @SerializedName("extendedIngredients")
    val ingredients: List<IngredientDto>,
    @SerializedName("analyzedInstructions")
    val instructions: List<InstructionDto>,
    @SerializedName("readyInMinutes")
    val cookTime: Int,
    @SerializedName("preparationMinutes")
    val prepTime: Int = 0,
    val servings: Int,
    val cuisines: List<String>,
    @SerializedName("dishTypes")
    val tags: List<String>,
    //val nutrition: NutritionDto?
) {
    fun toDomain(): Recipe = Recipe(
        id = id,
        title = title,
        imageUrl = image,
        description = summary.replace(Regex("<.*?>"), ""), // Remove HTML tags
        ingredients = ingredients.map { it.toDomain() },
        instructions = instructions.flatMap { instruction ->
            instruction.steps.map { it.step }
        },
        prepTime = prepTime,
        cookTime = cookTime,
        servings = servings,
        cuisine = cuisines.firstOrNull() ?: "",
        tags = tags,
      //  nutrition = nutrition?.toDomain() ?: NutritionInfo()
    )
}

data class IngredientDto(
    val name: String,
    val amount: Double,
    val unit: String,
    val originalString: String
) {
    fun toDomain(): Ingredient = Ingredient(
        name = name,
        amount = amount.toString(),
        unit = unit
    )
}

data class InstructionDto(
    val steps: List<StepDto>
)

data class StepDto(
    val number: Int,
    val step: String
)