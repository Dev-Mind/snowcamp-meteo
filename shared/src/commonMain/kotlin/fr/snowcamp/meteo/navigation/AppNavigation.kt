package fr.snowcamp.meteo.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import fr.snowcamp.meteo.screens.HomeScreen
import fr.snowcamp.meteo.screens.MeteoScreen

enum class Routes {
    HOME,
    METEO
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.HOME.name) {
        composable(Routes.HOME.name) {
            HomeScreen()
        }
        composable(Routes.METEO.name) {
            MeteoScreen()
        }
    }
}
