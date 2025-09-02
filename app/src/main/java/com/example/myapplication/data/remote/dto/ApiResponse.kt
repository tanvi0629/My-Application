package com.example.myapplication.data.remote.dto

data class ApiResponse<T>(
    val results: T,
    val offset: Int = 0,
    val number: Int = 0,
    val totalResults: Int = 0
)