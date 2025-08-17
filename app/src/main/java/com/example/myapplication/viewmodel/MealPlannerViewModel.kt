package com.example.myapplication.viewmodel


import androidx.lifecycle.ViewModel
import com.example.myapplication.data.MealPlan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MealPlannerViewModel : ViewModel() {

    private val _mealPlan = MutableStateFlow<MealPlan?>(null)
    val mealPlan: StateFlow<MealPlan?> = _mealPlan.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun generateMealPlan(targetCalories: Int) {
        _isLoading.value = true

        // Simulate meal plan generation
        val sampleMealPlan = MealPlan(
            id = "plan_1",
            targetCalories = targetCalories,
            targetProtein = (targetCalories * 0.3f / 4), // 30% of calories from protein
            isVeg = true,
            isNonVeg = false
        )

        _mealPlan.value = sampleMealPlan
        _isLoading.value = false
    }
}