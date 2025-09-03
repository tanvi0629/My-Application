package com.example.myapplication.ui.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.myapplication.R

@Composable
fun BottomNavigation(navController: NavController) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.MealPlanner,
        BottomNavItem.Recipes,
        BottomNavItem.Chat,
        BottomNavItem.Profile
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(painterResource(id = item.icon), contentDescription = item.title) },
                label = { Text(item.title) },
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        // Pop up to the start destination to avoid building up a large stack
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        // Avoid multiple copies of the same destination
                        launchSingleTop = true
                        // Restore state when reselecting a previously selected item
                        restoreState = true
                    }
                }
            )
        }
    }
}

sealed class BottomNavItem(val route: String, val icon: Int, val title: String) {
    object Home : BottomNavItem(Screen.Home.route, R.drawable.ic_home, "Home")
    //change it
    object MealPlanner : BottomNavItem(Screen.Home.route, R.drawable.ic_calender, "Planner")
    object Recipes : BottomNavItem(Screen.RecipeList.route, R.drawable.ic_food, "Recipes")
    //change it
    object Chat : BottomNavItem(Screen.Home.route, R.drawable.ic_chat, "Chat")
    object Profile : BottomNavItem(Screen.Profile.route, R.drawable.ic_person, "Profile")
}