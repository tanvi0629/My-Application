package com.example.myapplication.ui.navigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.screens.auth.LoginScreen
import com.example.myapplication.ui.screens.auth.SignUpScreen
import com.example.myapplication.ui.screens.main.HomeScreen
import com.example.myapplication.ui.screens.main.ChatBotScreen
import com.example.myapplication.ui.screens.main.InitialSetupScreen
import com.example.myapplication.ui.screens.main.ProfileScreen

@Composable
fun NavigationHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        // Auth screens
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToSignUp = {
                    navController.navigate(Screen.SignUp.route)
                },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.SignUp.route) {
            SignUpScreen(
                onNavigateToLogin = {
                    navController.navigateUp()
                },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.SignUp.route) { inclusive = true }
                    }
                }
            )
        }

        // Main screens
        composable(Screen.Home.route) {
            HomeScreen(

            )
        }

//        composable(Screen.MealPlanner.route) {
////            MealPlannerScreen(
////                onNavigateBack = {
////                    navController.navigateUp()
////                },
////                onNavigateToRecipeDetail = { recipeId ->
////                    navController.navigate(Screen.RecipeDetail.createRoute(recipeId))
////                }
////            )
//        }

        composable(Screen.RecipeList.route) {
//            RecipeListScreen(
//                onNavigateBack = {
//                    navController.navigateUp()
//                },
//                onNavigateToRecipeDetail = { recipeId ->
//                    navController.navigate(Screen.RecipeDetail.createRoute(recipeId))
//                }
//            )
        }

//        composable(
//            route = Screen.RecipeDetail.route,
//            //arguments = Screen.RecipeDetail.arguments
//        ) { backStackEntry ->
////            val recipeId = backStackEntry.arguments?.getString("recipeId") ?: ""
////            RecipeDetailScreen(
////                recipeId = recipeId,
////                onNavigateBack = {
////                    navController.navigateUp()
////                }
////            )
//        }

        composable(Screen.Profile.route) {
//            ProfileScreen(
//                onNavigateBack = {
//                    navController.navigateUp()
//                },
//                onNavigateToLogin = {
//                    navController.navigate(Screen.Login.route) {
//                        popUpTo(Screen.Home.route) { inclusive = true }
//                    }
//                }
//            )
        }

//        composable(Screen.ChatBot.route) {
//            ChatBotScreen(
//                onBackClick = {}
//            )
//        }
//
//        composable(Screen.InitialSetup.route){
//            InitialSetupScreen()
//        }
//    }
    }
}