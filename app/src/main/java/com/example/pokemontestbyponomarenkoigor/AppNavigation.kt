package com.example.pokemontestbyponomarenkoigor

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pokemontestbyponomarenkoigor.presentation.mainScreen.MainScreen
import com.example.pokemontestbyponomarenkoigor.presentation.pokUnitScreen.PokUnitScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "main_screen"
    ) {

        composable("main_screen") {
            MainScreen(navController)
        }
        composable(
            "pok_unit_screen/{pokId}",
            arguments = listOf(navArgument("pokId") { type = NavType.IntType })
        ) { backStackEntry ->
            val pokId = backStackEntry.arguments?.getInt("pokId") ?: 1
            PokUnitScreen(
                pokId = pokId,
                onBackClick = { navController.popBackStack() })
        }
    }
}