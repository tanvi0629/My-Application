package com.example.myapplication.data.repository

import com.example.myapplication.data.model.ChatMessage
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepository @Inject constructor() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: Flow<List<ChatMessage>> = _messages.asStateFlow()

    suspend fun sendMessage(message: String): Result<Unit> {
        return try {
            val userMessage = ChatMessage(
                id = UUID.randomUUID().toString(),
                message = message,
                isFromUser = true,
                timestamp = System.currentTimeMillis()
            )

            val currentMessages = _messages.value
            _messages.value = currentMessages + userMessage

            // Simulate AI response delay
            delay(1000)

            val botResponse = generateBotResponse(message)
            _messages.value = _messages.value + botResponse

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun generateBotResponse(userMessage: String): ChatMessage {
        val response = when {
            userMessage.contains("recipe", ignoreCase = true) -> {
                "I'd be happy to help you find recipes! What type of cuisine or ingredients are you interested in?"
            }
            userMessage.contains("meal plan", ignoreCase = true) -> {
                "Great! I can help you create a personalized meal plan. What are your dietary preferences and goals?"
            }
            userMessage.contains("nutrition", ignoreCase = true) -> {
                "Nutrition is important! Would you like me to analyze the nutritional content of a specific recipe or meal?"
            }
            userMessage.contains("ingredient", ignoreCase = true) -> {
                "What ingredients do you have? I can suggest recipes based on what's available in your kitchen."
            }
            else -> {
                "I'm here to help with meal planning, recipes, and nutrition questions. How can I assist you today?"
            }
        }

        val suggestions = listOf(
            "Find healthy recipes",
            "Create weekly meal plan",
            "Analyze nutrition",
            "Recipe suggestions"
        )

        return ChatMessage(
            id = UUID.randomUUID().toString(),
            message = response,
            isFromUser = false,
            timestamp = System.currentTimeMillis(),
            suggestions = suggestions
        )
    }

}

fun setUserId(userId: String) {
    _currentUserId.value = userId
}

fun createMealPlan(title: String, description: String, startDate: Long, endDate: Long) {
    viewModelScope.launch {
        _uiState.update { it.copy(isLoading = true, error = null) }

        val mealPlan = MealPlan(
            id = UUID.randomUUID().toString(),
            userId = _currentUserId.value,
            title = title,
            description = description,
            startDate = startDate,
            endDate = endDate,
            isActive = true
        )

        mealPlanRepository.saveMealPlan(mealPlan).fold(
            onSuccess = {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        isSuccess = true
                    )
                }
            },
            onFailure = { error ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = error.message ?: "Failed to create meal plan"
                    )
                }
            }
        )
    }
}

fun updateMealPlan(mealPlan: MealPlan) {
    viewModelScope.launch {
        _uiState.update { it.copy(isLoading = true, error = null) }

        mealPlanRepository.updateMealPlan(mealPlan).fold(
            onSuccess = {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        isSuccess = true
                    )
                }
            },
            onFailure = { error ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = error.message ?: "Failed to update meal plan"
                    )
                }
            }
        )
    }
}

fun deleteMealPlan(mealPlanId: String) {
    viewModelScope.launch {
        _uiState.update { it.copy(isLoading = true, error = null) }

        mealPlanRepository.deleteMealPlan(mealPlanId).fold(
            onSuccess = {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        isSuccess = true
                    )
                }
            },
            onFailure = { error ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = error.message ?: "Failed to delete meal plan"
                    )
                }
            }
        )
    }
}

fun clearError() {
    _uiState.update { it.copy(error = null) }
}

fun clearSuccess() {
    _uiState.update { it.copy(isSuccess = false) }
}

data class MealPlannerUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null,
    val mealPlans: List<MealPlan> = emptyList(),
    val activeMealPlan: MealPlan? = null
)