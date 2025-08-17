package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.navigation.NavigationHost
import com.example.myapplication.ui.theme.MealPlannerAppTheme
import com.example.myapplication.viewmodel.AuthViewModel
import com.example.myapplication.viewmodel.MealPlannerViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val authViewModel = AuthViewModel(this)
        val mealPlannerViewModel = MealPlannerViewModel()

        setContent {
            MealPlannerAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavigationHost(
                        navController = navController,
                        authViewModel = authViewModel,
                        mealPlannerViewModel = mealPlannerViewModel
                    )
                }
            }
        }
    }
}