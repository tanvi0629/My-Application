package com.example.myapplication.ui.navigation


import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.ui.screens.*
import com.example.myapplication.ui.screens.auth.LoginScreen
import com.example.myapplication.ui.screens.auth.SignUpScreen
import com.example.myapplication.ui.screens.main.ChatBotScreen
import com.example.myapplication.ui.screens.main.InitialSetupScreen
import com.example.myapplication.ui.screens.profile.SettingsScreen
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
        startDestination = Screen.Login.route,
        modifier = modifier
    ) {

        // ---------- LOGIN ----------
        // NavGraph.kt
// ...
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToSignUp = { // <--- Line 30
//                    navController.navigate(Screen.InitialSetup.route) {
//                        popUpTo(Screen.Login.route) { inclusive = true }
//                    }
                },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route)
                }
            )
        }
// ...


        // ---------- SIGNUP ----------
        composable(Screen.SignUp.route) {
            SignUpScreen(
                onNavigateToLogin = {
//                    navController.navigate(Screen.InitialSetup.route) {
//                        popUpTo(Screen.SignUp.route) { inclusive = true }
//                    }
                },
                onNavigateToHome = {
                    navController.popBackStack()
                }
            )
        }

        // ---------- INITIAL SETUP ----------
//        composable(Screen.InitialSetup.route) {
//            InitialSetupScreen(
//                onSetupComplete = {
////                    navController.navigate(Screen.MealPlanner.route) {
////                        popUpTo(Screen.InitialSetup.route) { inclusive = true }
////                    }
//                }
//            )
//        }

        // ---------- MEAL PLANNER ----------
//        composable(Screen.ChatBot.route) {
//            ChatBotScreen(
//                onBackClick = { }
//            )
//        }

        // ---------- SETTINGS ----------
//        composable(Screen.Settings.route) {
//            SettingsScreen(
//                onBackClick = { navController.popBackStack() }
//            )
//        }
//
//        // ---------- CHATBOT ----------
//        composable(Screen.ChatBot.route) {
//            ChatBotScreen(
//                onBackClick = { navController.popBackStack() }
//            )
//        }
    }
}

