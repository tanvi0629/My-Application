package com.example.myapplication.utils

import android.util.Patterns

object ValidationUtils {

    fun isValidEmail(email: String): Boolean {
        return email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    fun isValidDisplayName(displayName: String): Boolean {
        return displayName.isNotBlank() && displayName.length >= 2
    }

    fun passwordsMatch(password: String, confirmPassword: String): Boolean {
        return password == confirmPassword
    }

    fun isValidMealPlanTitle(title: String): Boolean {
        return title.isNotBlank() && title.length >= 3
    }

    fun isValidDateRange(startDate: Long, endDate: Long): Boolean {
        return startDate < endDate && startDate >= System.currentTimeMillis()
    }
}