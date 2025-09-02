//package com.example.myapplication.ui.screens
//
//
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import com.google.accompanist.systemuicontroller.rememberSystemUiController
//
//import com.google.accompanist.flowlayout.FlowRow
//import com.example.myapplication.ui.components.DropdownMenuField
//import com.example.myapplication.ui.components.SelectableChip
//import com.example.myapplication.viewmodel.AuthViewModel
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun InitialSetupScreen(
//    onSetupComplete: () -> Unit,
//    authViewModel: AuthViewModel
//) {
//    var bodyWeight by remember { mutableStateOf("") }
//    var height by remember { mutableStateOf("") }
//    var age by remember { mutableStateOf("") }
//    var gender by remember { mutableStateOf("") }
//    var activityLevel by remember { mutableStateOf("") }
//
//    var selectedAllergies by remember { mutableStateOf(setOf<String>()) }
//    var selectedDietaryPrefs by remember { mutableStateOf(setOf<String>()) }
//    var selectedConditions by remember { mutableStateOf(setOf<String>()) }
//
//    val genderOptions = listOf("Male", "Female", "Other")
//    val activityOptions = listOf("Sedentary", "Lightly Active", "Moderately Active", "Very Active", "Extremely Active")
//    val allergies = listOf("Sugar", "BP", "Thyroid", "Cholesterol", "Diabetes", "Heart Disease")
//    val dietaryPrefs = listOf("Vegetarian", "Non-Vegetarian", "Vegan", "Keto", "Low-Carb", "High-Protein")
//    val conditions = listOf("Diabetes", "Hypertension", "Heart Disease", "PCOD/PCOS", "Thyroid", "Kidney Disease")
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(24.dp)
//            .verticalScroll(rememberScrollState()),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Text(
//            text = "Initial Setup",
//            fontSize = 28.sp,
//            fontWeight = FontWeight.Bold,
//            color = MaterialTheme.colorScheme.primary
//        )
//
//        Spacer(modifier = Modifier.height(32.dp))
//
//        OutlinedTextField(
//            value = bodyWeight,
//            onValueChange = { bodyWeight = it },
//            label = { Text("Body Weight (kg)") },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        OutlinedTextField(
//            value = height,
//            onValueChange = { height = it },
//            label = { Text("Height (cm)") },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        DropdownMenuField(
//            value = gender,
//            onValueChange = { gender = it },
//            label = "Gender",
//            options = genderOptions,
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        OutlinedTextField(
//            value = age,
//            onValueChange = { age = it },
//            label = { Text("Age") },
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        DropdownMenuField(
//            value = activityLevel,
//            onValueChange = { activityLevel = it },
//            label = "Activity Level",
//            options = activityOptions,
//            modifier = Modifier.fillMaxWidth()
//        )
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Text(
//            text = "Allergies",
//            fontSize = 16.sp,
//            fontWeight = FontWeight.Bold,
//            modifier = Modifier.align(Alignment.Start)
//        )
//
//        Spacer(modifier = Modifier.height(8.dp))
//
//        FlowRow(
//            modifier = Modifier.fillMaxWidth(),
//            mainAxisSpacing = 8.dp,
//            crossAxisSpacing = 8.dp
//        ) {
//            allergies.forEach { allergy ->
//                SelectableChip(
//                    text = allergy,
//                    selected = selectedAllergies.contains(allergy),
//                    onSelectionChanged = { isSelected ->
//                        selectedAllergies = if (isSelected) {
//                            selectedAllergies + allergy
//                        } else {
//                            selectedAllergies - allergy
//                        }
//                    }
//                )
//            }
//        }
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Text(
//            text = "Dietary Preferences",
//            fontSize = 16.sp,
//            fontWeight = FontWeight.Bold,
//            modifier = Modifier.align(Alignment.Start)
//        )
//
//        Spacer(modifier = Modifier.height(8.dp))
//
//        FlowRow(
//            modifier = Modifier.fillMaxWidth(),
//            mainAxisSpacing = 8.dp,
//            crossAxisSpacing = 8.dp
//        ) {
//            dietaryPrefs.forEach { pref ->
//                SelectableChip(
//                    text = pref,
//                    selected = selectedDietaryPrefs.contains(pref),
//                    onSelectionChanged = { isSelected ->
//                        selectedDietaryPrefs = if (isSelected) {
//                            selectedDietaryPrefs + pref
//                        } else {
//                            selectedDietaryPrefs - pref
//                        }
//                    }
//                )
//            }
//        }
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Text(
//            text = "Pre-existing Conditions",
//            fontSize = 16.sp,
//            fontWeight = FontWeight.Bold,
//            modifier = Modifier.align(Alignment.Start)
//        )
//
//        Spacer(modifier = Modifier.height(8.dp))
//
//        FlowRow(
//            modifier = Modifier.fillMaxWidth(),
//            mainAxisSpacing = 8.dp,
//            crossAxisSpacing = 8.dp
//        ) {
//            conditions.forEach { condition ->
//                SelectableChip(
//                    text = condition,
//                    selected = selectedConditions.contains(condition),
//                    onSelectionChanged = { isSelected ->
//                        selectedConditions = if (isSelected) {
//                            selectedConditions + condition
//                        } else {
//                            selectedConditions - condition
//                        }
//                    }
//                )
//            }
//        }
//
//        Spacer(modifier = Modifier.height(32.dp))
//
//        Button(
//            onClick = {
//                authViewModel.completeSetup()
//                onSetupComplete()
//            },
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text("Complete Setup", fontSize = 16.sp)
//        }
//
//        Spacer(modifier = Modifier.height(24.dp))
//    }
//}

package com.example.myapplication.ui.screens.main

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun InitialSetupScreen(
    onSetupComplete: () -> Unit
) {
    var age by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Initial Setup", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = height,
            onValueChange = { height = it },
            label = { Text("Height (cm)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = weight,
            onValueChange = { weight = it },
            label = { Text("Weight (kg)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onSetupComplete() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Complete Setup")
        }
    }
}
