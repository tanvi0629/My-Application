package com.example.myapplication.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MealPlan(
    val id: String = "",
    val userId: String = "",
    val title: String = "",
    val description: String = "",
    val startDate: Long = 0L,
    val endDate: Long = 0L,
    val meals: List<Meal> = emptyList(),
    val totalCalories: Int = 0,
    val totalCost: Double = 0.0,
    val createdAt: Long = System.currentTimeMillis(),
    val isActive: Boolean = false
) : Parcelable