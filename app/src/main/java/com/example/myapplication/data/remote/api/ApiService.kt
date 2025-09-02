package com.example.myapplication.data.remote.api

import com.example.myapplication.data.remote.dto.ApiResponse
import com.example.myapplication.data.remote.dto.RecipeDto
import com.example.myapplication.data.remote.dto.NutritionDto
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @GET("recipes/search")
    suspend fun searchRecipes(
        @Query("query") query: String,
        @Query("apiKey") apiKey: String,
        @Query("number") number: Int = 10
    ): Response<ApiResponse<List<RecipeDto>>>

    @GET("recipes/{id}/information")
    suspend fun getRecipeDetails(
        @Path("id") recipeId: String,
        @Query("apiKey") apiKey: String
    ): Response<RecipeDto>

    @GET("recipes/random")
    suspend fun getRandomRecipes(
        @Query("apiKey") apiKey: String,
        @Query("number") number: Int = 10,
        @Query("tags") tags: String? = null
    ): Response<ApiResponse<List<RecipeDto>>>
}