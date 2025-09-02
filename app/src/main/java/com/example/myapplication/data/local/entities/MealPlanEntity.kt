package com.example.myapplication.data.local.entities
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.myapplication.data.model.MealPlan

@Entity(tableName = "meal_plans")
data class MealPlanEntity(
    @PrimaryKey
    val id: String,
    val userId: String,
    val title: String,
    val description: String,
    val startDate: Long,
    val endDate: Long,
    val meals: String, // JSON string
    val totalCalories: Int,
    val totalCost: Double,
    val createdAt: Long,
    val isActive: Boolean
) {
    fun toDomain(): MealPlan = MealPlan(
        id = id,
        userId = userId,
        title = title,
        description = description,
        startDate = startDate,
        endDate = endDate,
        meals = emptyList(), // Parse from JSON
        totalCalories = totalCalories,
        totalCost = totalCost,
        createdAt = createdAt,
        isActive = isActive
    )
}

fun MealPlan.toEntity(): MealPlanEntity = MealPlanEntity(
    id = id,
    userId = userId,
    title = title,
    description = description,
    startDate = startDate,
    endDate = endDate,
    meals = "", // Convert to JSON
    totalCalories = totalCalories,
    totalCost = totalCost,
    createdAt = createdAt,
    isActive = isActive
)