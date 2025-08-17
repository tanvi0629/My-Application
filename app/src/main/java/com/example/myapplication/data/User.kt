package com.example.myapplication.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    val userId: String = "",
    val email: String = "",
    val name: String = "",
    val bodyWeight: Float = 0f,
    val height: Float = 0f,
    val age: Int = 0,
    val gender: String = "",
    val activityLevel: String = "",
    val allergies: List<String> = emptyList(),
    val dietaryPreferences: List<String> = emptyList(),
    val preExistingConditions: List<String> = emptyList()
) : Parcelable