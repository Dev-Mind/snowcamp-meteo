package fr.snowcamp.meteo.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun AppLayout() {
    Box(modifier = Modifier.fillMaxSize()) {
        AppNavigation()
    }
}
