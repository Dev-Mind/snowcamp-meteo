package fr.snowcamp.meteo

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import fr.snowcamp.meteo.navigation.AppLayout

@Composable
@PhonePreview
fun App() {
    MaterialTheme {
        AppLayout()
    }
}
