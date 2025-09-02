package com.example.myapplication.utils

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SharedPrefsHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private const val PREF_NAME = "meal_planner_prefs"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_FIRST_TIME = "first_time"
        private const val KEY_THEME_MODE = "theme_mode"
    }

    private val sharedPrefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveUserId(userId: String) {
        sharedPrefs.edit().putString(KEY_USER_ID, userId).apply()
    }

    fun getUserId(): String? {
        return sharedPrefs.getString(KEY_USER_ID, null)
    }

    fun setFirstTime(isFirstTime: Boolean) {
        sharedPrefs.edit().putBoolean(KEY_FIRST_TIME, isFirstTime).apply()
    }

    fun isFirstTime(): Boolean {
        return sharedPrefs.getBoolean(KEY_FIRST_TIME, true)
    }

    fun setThemeMode(themeMode: String) {
        sharedPrefs.edit().putString(KEY_THEME_MODE, themeMode).apply()
    }

    fun getThemeMode(): String {
        return sharedPrefs.getString(KEY_THEME_MODE, "system") ?: "system"
    }

    fun clearAll() {
        sharedPrefs.edit().clear().apply()
    }
}