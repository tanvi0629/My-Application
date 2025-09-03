package com.example.myapplication.data.repository

import com.example.myapplication.data.model.ChatMessage
import com.example.myapplication.data.remote.api.ApiService
import com.example.myapplication.data.remote.firebase.FirestoreService
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepository @Inject constructor(
    private val firestoreService: FirestoreService,
    private val apiService: ApiService
) {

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

            _messages.value = _messages.value + userMessage

            // simulate bot reply
            delay(1000)
            val botResponse = generateBotResponse(message)
            _messages.value = _messages.value + botResponse

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun clearChat() {
        _messages.value = emptyList()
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
