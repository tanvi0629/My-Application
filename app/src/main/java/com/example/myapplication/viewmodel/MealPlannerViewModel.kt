package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.MealPlan
import com.example.myapplication.data.model.Recipe
import com.example.myapplication.data.repository.MealPlanRepository
import com.example.myapplication.data.repository.RecipeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MealPlannerViewModel @Inject constructor(
    private val mealPlanRepository: MealPlanRepository,
    private val recipeRepository: RecipeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MealPlannerUiState())
    val uiState: StateFlow<MealPlannerUiState> = _uiState.asStateFlow()

    private val _mealPlans = MutableStateFlow<List<MealPlan>>(emptyList())
    val mealPlans: StateFlow<List<MealPlan>> = _mealPlans.asStateFlow()

    private val _recipes = MutableStateFlow<List<Recipe>>(emptyList())
    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    init {
        loadMealPlans()
        loadRecipes()
    }

    fun loadMealPlans() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
//                mealPlanRepository.getAllMealPlans().collect { mealPlans ->
//                    _mealPlans.value = mealPlans
//                    _uiState.value = _uiState.value.copy(
//                        isLoading = false,
//                        error = null
//                    )
//                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error occurred"
                )
            }
        }
    }

    fun loadRecipes() {
        viewModelScope.launch {
            try {
                recipeRepository.getAllRecipes().collect { recipes ->
                    _recipes.value = recipes
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to load recipes"
                )
            }
        }
    }

    fun createMealPlan(mealPlan: MealPlan) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                //mealPlanRepository.insertMealPlan(mealPlan)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to create meal plan"
                )
            }
        }
    }

    fun deleteMealPlan(mealPlanId: String) {
        viewModelScope.launch {
            try {
                mealPlanRepository.deleteMealPlan(mealPlanId)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to delete meal plan"
                )
            }
        }
    }

    fun searchRecipes(query: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val searchResults = recipeRepository.searchRecipes(query)
                //_recipes.value = searchResults
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to search recipes"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class MealPlannerUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)