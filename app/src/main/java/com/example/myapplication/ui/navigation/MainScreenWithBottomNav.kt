package com.example.myapplication.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.myapplication.viewmodel.AuthViewModel

@Composable
fun MainScreenWithBottomNav(
    navController: NavController,
    authViewModel: AuthViewModel
) {
    Scaffold(
        bottomBar = { BottomNavigation(navController) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            HomeScreen(
                authViewModel = authViewModel,
                onNavigateToMealPlanner = {
                    navController.navigate(Screen.MealPlanner.route)
                },
                onNavigateToRecipes = {
                    navController.navigate(Screen.Recipes.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                }
            )
        }
    }
}