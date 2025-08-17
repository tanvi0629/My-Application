package com.example.myapplication.utils

import android.content.Context
import android.content.SharedPreferences
import com.example.myapplication.data.User

class SharedPrefsHelper(context: Context) {
    private val sharedPrefs: SharedPreferences = context.getSharedPreferences("MealPlannerPrefs", Context.MODE_PRIVATE)

    companion object {
        const val KEY_IS_LOGGED_IN = "is_logged_in"
        const val KEY_USER_ID = "user_id"
        const val KEY_USER_EMAIL = "user_email"
        const val KEY_USER_NAME = "user_name"
        const val KEY_SETUP_COMPLETED = "setup_completed"
    }

    fun saveUserSession(user: User) {
        sharedPrefs.edit().apply {
            putBoolean(KEY_IS_LOGGED_IN, true)
            putString(KEY_USER_ID, user.userId)
            putString(KEY_USER_EMAIL, user.email)
            putString(KEY_USER_NAME, user.name)
            apply()
        }
    }

    fun isLoggedIn(): Boolean = sharedPrefs.getBoolean(KEY_IS_LOGGED_IN, false)

    fun getCurrentUserId(): String = sharedPrefs.getString(KEY_USER_ID, "") ?: ""

    fun getCurrentUserName(): String = sharedPrefs.getString(KEY_USER_NAME, "") ?: ""

    fun setSetupCompleted(completed: Boolean) {
        sharedPrefs.edit().putBoolean(KEY_SETUP_COMPLETED, completed).apply()
    }

    fun isSetupCompleted(): Boolean = sharedPrefs.getBoolean(KEY_SETUP_COMPLETED, false)

    fun clearSession() {
        sharedPrefs.edit().clear().apply()
    }
}