package com.example.myapplication.ui.screens.main


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.myapplication.ui.components.CustomCard
import com.example.myapplication.ui.components.SectionHeader
import com.example.myapplication.viewmodel.MealPlannerViewModel
import com.example.myapplication.viewmodel.RecipeViewModel
import com.google.firebase.auth.FirebaseAuth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToMealPlanner: () -> Unit,
    onNavigateToRecipes: () -> Unit,
    onNavigateToChat: () -> Unit,
    mealPlannerViewModel: MealPlannerViewModel = hiltViewModel(),
    recipeViewModel: RecipeViewModel = hiltViewModel()
) {
    val currentUser = FirebaseAuth.getInstance().currentUser
    val activeMealPlan by mealPlannerViewModel.activeMealPlan.collectAsState(initial = null)
    val recipeState by recipeViewModel.uiState.collectAsState()

    LaunchedEffect(currentUser) {
        currentUser?.let { user ->
            mealPlannerViewModel.setUserId(user.uid)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Top Bar
        TopAppBar(
            title = {
                Column {
                    Text(
                        text = "Good ${getGreeting()}!",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    currentUser?.displayName?.let { name ->
                        Text(
                            text = name,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Quick Actions
            item {
                SectionHeader(title = "Quick Actions")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickActionCard(
                        title = "Create Meal Plan",
                        icon = Icons.Default.Add,
                        onClick = onNavigateToMealPlanner,
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionCard(
                        title = "Browse Recipes",
                        icon = Icons.Default.Add, // Replace with appropriate icon
                        onClick = onNavigateToRecipes,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Today's Meals
            item {
                SectionHeader(title = "Today's Plan")
                activeMealPlan?.let { mealPlan ->
                    CustomCard {
                        Text(
                            text = mealPlan.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${mealPlan.meals.size} meals planned",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                } ?: run {
                    CustomCard(
                        onClick = onNavigateToMealPlanner
                    ) {
                        Text(
                            text = "No active meal plan",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = "Tap to create your first meal plan",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Featured Recipes
            item {
                SectionHeader(title = "Featured Recipes")
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(horizontal = 4.dp)
                ) {
                    items(recipeState.randomRecipes.take(5)) { recipe ->
                        RecipeCard(
                            title = recipe.title,
                            imageUrl = recipe.imageUrl,
                            cookTime = recipe.cookTime,
                            onClick = { /* Navigate to recipe detail */ }
                        )
                    }
                }
            }

            // Nutrition Summary
            item {
                SectionHeader(title = "This Week's Nutrition")
                CustomCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        NutritionStat("Calories", "1,850")
                        NutritionStat("Protein", "120g")
                        NutritionStat("Carbs", "200g")
                        NutritionStat("Fat", "65g")
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    CustomCard(
        modifier = modifier,
        onClick = onClick
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
        )
    }
}