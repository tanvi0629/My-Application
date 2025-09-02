package com.example.myapplication.ui.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.ui.screens.*
import com.example.myapplication.ui.screens.auth.LoginScreen
import com.example.myapplication.ui.screens.auth.SignUpScreen
import com.example.myapplication.ui.screens.main.MealPlannerScreen
import com.example.myapplication.viewmodel.AuthViewModel
import com.example.myapplication.viewmodel.MealPlannerViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    mealPlannerViewModel: MealPlannerViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Routes.Login.route,
        modifier = modifier
    ) {

        // ---------- LOGIN ----------
        // NavGraph.kt
// ...
        composable(Routes.Login.route) {
            LoginScreen(
                authViewModel = authViewModel,
                // vv THIS IS WHERE THE ERROR LIKELY IS vv
                onLoginSuccess = { // <--- Line 30
                    navController.navigate(Routes.InitialSetup.route) {
                        popUpTo(Routes.Login.route) { inclusive = true }
                    }
                },
                onSignUpClick = {
                    navController.navigate(Routes.SignUp.route)
                }
            )
        }
// ...


        // ---------- SIGNUP ----------
        composable(Routes.SignUp.route) {
            SignUpScreen(
                authViewModel = authViewModel,
                onSignUpSuccess = {
                    navController.navigate(Routes.InitialSetup.route) {
                        popUpTo(Routes.SignUp.route) { inclusive = true }
                    }
                },
                onLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        // ---------- INITIAL SETUP ----------
        composable(Routes.InitialSetup.route) {
            InitialSetupScreen(
                onSetupComplete = {
                    navController.navigate(Routes.MealPlanner.route) {
                        popUpTo(Routes.InitialSetup.route) { inclusive = true }
                    }
                }
            )
        }

        // ---------- MEAL PLANNER ----------
        composable(Routes.MealPlanner.route) {
            MealPlannerScreen(
                mealPlannerViewModel = mealPlannerViewModel,
                // Navigation handled inside screen, so no parameters here
            )
        }

        // ---------- SETTINGS ----------
        composable(Routes.Settings.route) {
            SettingsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        // ---------- CHATBOT ----------
        composable(Routes.ChatBot.route) {
            ChatBotScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

