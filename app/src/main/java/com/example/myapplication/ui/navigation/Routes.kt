package com.example.myapplication.ui.navigation

sealed class Screens(val route: String) {
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object Home : Screen("home")
    object CreateMealPlan : Screen("create_meal_plan")
    object RecipeList : Screen("recipe_list")
    object Profile : Screen("profile")
}
//Screen.kt


