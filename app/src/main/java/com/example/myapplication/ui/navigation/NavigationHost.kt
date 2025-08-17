package com.example.myapplication.ui.navigation



import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.ui.screens.*
import com.example.myapplication.viewmodel.AuthViewModel
import com.example.myapplication.viewmodel.MealPlannerViewModel

@Composable
fun NavigationHost(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    mealPlannerViewModel: MealPlannerViewModel
) {
    val isLoggedIn by authViewModel.isLoggedIn.collectAsState()
    val isSetupCompleted by authViewModel.isSetupCompleted.collectAsState()

    val startDestination = when {
        !isLoggedIn -> "login"
        !isSetupCompleted -> "initial_setup"
        else -> "meal_planner"
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("signup") {
            SignUpScreen(
                onNavigateToLogin = { navController.navigate("login") },
                onSignUpSuccess = { navController.navigate("initial_setup") },
                authViewModel = authViewModel
            )
        }

        composable("login") {
            LoginScreen(
                onNavigateToSignUp = { navController.navigate("signup") },
                onLoginSuccess = {
                    if (isSetupCompleted) {
                        navController.navigate("meal_planner")
                    } else {
                        navController.navigate("initial_setup")
                    }
                },
                authViewModel = authViewModel
            )
        }

        composable("initial_setup") {
            InitialSetupScreen(
                onSetupComplete = { navController.navigate("meal_planner") },
                authViewModel = authViewModel
            )
        }

        composable("meal_planner") {
            MealPlannerScreen(
                onNavigateToSettings = { navController.navigate("settings") },
                onNavigateToChatBot = { navController.navigate("chatbot") },
                onLogout = { navController.navigate("login") },
                authViewModel = authViewModel,
                mealPlannerViewModel = mealPlannerViewModel
            )
        }

        composable("settings") {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable("chatbot") {
            ChatBotScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}