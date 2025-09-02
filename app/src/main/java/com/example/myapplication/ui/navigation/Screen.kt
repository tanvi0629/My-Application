package com.example.myapplication.ui.navigation

sealed class Screen(val route: String) {
    // Auth screens
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object ForgotPassword : Screen("forgot_password")

    // Main screens
    object Home : Screen("home")
    object MealPlanner : Screen("meal_planner")
    object RecipeList : Screen("recipe_list")
    object RecipeDetail : Screen("recipe_detail/{recipeId}") {
        fun createRoute(recipeId: String) = "recipe_detail/$recipeId"
    }
    object CreateMealPlan : Screen("create_meal_plan")
    object EditMealPlan : Screen("edit_meal_plan/{mealPlanId}") {
        fun createRoute(mealPlanId: String) = "edit_meal_plan/$mealPlanId"
    }

    // Chat screen
    object ChatBot : Screen("chatbot")

    // Profile screens
    object Profile : Screen("profile")
    object Settings : Screen("settings")
    object Preferences : Screen("preferences")
    object EditProfile : Screen("edit_profile")

    // Onboarding screens
    object Welcome : Screen("welcome")
    object Onboarding : Screen("onboarding")
    object InitialSetup : Screen("initial_setup")
}