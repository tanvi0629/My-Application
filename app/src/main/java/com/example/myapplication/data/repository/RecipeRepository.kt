package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.RecipeDao
import com.example.myapplication.data.local.entities.toEntity
import com.example.myapplication.data.model.Recipe
import com.example.myapplication.data.remote.api.ApiService
import com.example.myapplication.data.remote.firebase.FirestoreService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RecipeRepository @Inject constructor(
    private val recipeDao: RecipeDao,
    private val firestoreService: FirestoreService,
    private val apiService: ApiService
) {

    companion object {
        private const val API_KEY = "your_spoonacular_api_key" // Replace with your actual API key
    }

    // Local database flows
    fun getAllRecipes(): Flow<List<Recipe>> =
        recipeDao.getAllRecipes().map { entities -> entities.map { it.toDomain() } }

    fun getRecipeById(recipeId: String): Flow<Recipe?> =
        recipeDao.getRecipeById(recipeId).map { it?.toDomain() }

    fun getFavoriteRecipes(): Flow<List<Recipe>> =
        recipeDao.getFavoriteRecipes().map { entities -> entities.map { it.toDomain() } }

    fun searchRecipes(query: String): Flow<List<Recipe>> =
        recipeDao.searchRecipes(query).map { entities -> entities.map { it.toDomain() } }

    // Remote API calls
    suspend fun searchRecipesOnline(query: String): Result<List<Recipe>> {
        return try {
            val response = apiService.searchRecipes(query, API_KEY)
            if (response.isSuccessful) {
                val recipes = response.body()?.results?.map { it.toDomain() } ?: emptyList()
                // Cache locally
                recipeDao.insertRecipes(recipes.map { it.toEntity() })
                Result.success(recipes)
            } else {
                Result.failure(Exception("API request failed with code ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getRandomRecipes(tags: String? = null): Result<List<Recipe>> {
        return try {
            val response = apiService.getRandomRecipes(API_KEY,)
            if (response.isSuccessful) {
                val recipes = response.body()?.results?.map { it.toDomain() } ?: emptyList()
                recipeDao.insertRecipes(recipes.map { it.toEntity() })
                Result.success(recipes)
            } else {
                Result.failure(Exception("API request failed with code ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Firestore & local operations
    suspend fun saveRecipe(recipe: Recipe): Result<Unit> {
        return try {
            recipeDao.insertRecipe(recipe.toEntity())
            firestoreService.saveDocument("recipes", recipe.id, recipe).fold(
                onSuccess = { Result.success(Unit) },
                onFailure = { Result.failure(it) }
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateFavoriteStatus(recipeId: String, isFavorite: Boolean): Result<Unit> {
        return try {
            recipeDao.updateFavoriteStatus(recipeId, isFavorite)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteRecipe(recipeId: String): Result<Unit> {
        return try {
            firestoreService.deleteDocument("recipes", recipeId).fold(
                onSuccess = { Result.success(Unit) },
                onFailure = { Result.failure(it) }
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
