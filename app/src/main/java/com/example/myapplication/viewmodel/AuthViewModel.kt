package com.example.myapplication.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.DatabaseHelper
import com.example.myapplication.data.User
import com.example.myapplication.utils.SharedPrefsHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.*

class AuthViewModel(private val context: Context) : ViewModel() {

    private val databaseHelper = DatabaseHelper(context)
    private val sharedPrefsHelper = SharedPrefsHelper(context)

    private val _authState = MutableStateFlow<AuthState>(AuthState.Initial)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    private val _isLoggedIn = MutableStateFlow(sharedPrefsHelper.isLoggedIn())
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    private val _isSetupCompleted = MutableStateFlow(sharedPrefsHelper.isSetupCompleted())
    val isSetupCompleted: StateFlow<Boolean> = _isSetupCompleted.asStateFlow()

    fun signUp(userId: String, password: String, email: String, name: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading

            val user = User(
                userId = userId,
                email = email,
                name = name
            )

            if (databaseHelper.insertUser(user, password)) {
                sharedPrefsHelper.saveUserSession(user)
                _isLoggedIn.value = true
                _authState.value = AuthState.Success("Sign up successful!")
            } else {
                _authState.value = AuthState.Error("Sign up failed. Please try again.")
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading

            val user = databaseHelper.validateUser(email, password)
            if (user != null) {
                sharedPrefsHelper.saveUserSession(user)
                _isLoggedIn.value = true
                _isSetupCompleted.value = sharedPrefsHelper.isSetupCompleted()
                _authState.value = AuthState.Success("Login successful!")
            } else {
                _authState.value = AuthState.Error("Invalid credentials")
            }
        }
    }

    fun logout() {
        sharedPrefsHelper.clearSession()
        _isLoggedIn.value = false
        _isSetupCompleted.value = false
    }

    fun completeSetup() {
        sharedPrefsHelper.setSetupCompleted(true)
        _isSetupCompleted.value = true
    }

    fun clearAuthState() {
        _authState.value = AuthState.Initial
    }

    sealed class AuthState {
        object Initial : AuthState()
        object Loading : AuthState()
        data class Success(val message: String) : AuthState()
        data class Error(val message: String) : AuthState()
    }
}