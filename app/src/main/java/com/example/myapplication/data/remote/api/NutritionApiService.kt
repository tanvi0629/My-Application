//package com.example.myapplication.data.remote.api
//
//import com.example.myapplication.data.remote.dto.NutritionDto
//import retrofit2.Response
//import retrofit2.http.*
//
//interface NutritionApiService {
//
//    @GET("nutrition")
//    suspend fun getNutritionInfo(
//        @Query("ingredientList") ingredients: String,
//        @Query("servings") servings: Int,
//        @Query("apiKey") apiKey: String
//    ): Response<NutritionDto>
//
//    @POST("nutrition/analyze")
//    suspend fun analyzeRecipe(
//        @Body recipe: Map<String, Any>,
//        @Query("apiKey") apiKey: String
//    ): Response<NutritionDto>
//}
