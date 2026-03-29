package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.screens.CalculatorScreen
import com.example.myapplication.ui.screens.HistoryScreen
import com.example.myapplication.viewmodel.CalculatorViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val calculatorViewModel: CalculatorViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "calculator"
    ) {
        composable("calculator") {
            CalculatorScreen(
                viewModel = calculatorViewModel,
                onNavigateToHistory = {
                    navController.navigate("history")
                }
            )
        }
        composable("history") {
            HistoryScreen(
                viewModel = calculatorViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
