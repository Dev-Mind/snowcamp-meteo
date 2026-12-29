package fr.snowcamp.meteo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import fr.snowcamp.meteo.ui.screens.HomeScreen
import fr.snowcamp.meteo.ui.screens.MeteoScreen
import fr.snowcamp.meteo.ui.screens.MeteoScreenViewModel
import org.koin.compose.viewmodel.koinViewModel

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
            val viewModel = koinViewModel<MeteoScreenViewModel>()
            val screenState by viewModel.screenState.collectAsState()
            MeteoScreen(
                screenState = screenState,
                updateCityName = { viewModel.updateCityName(it) },
                refreshMeteo = { viewModel.refreshMeteo() }
            )
        }
    }
}
