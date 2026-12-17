package fr.snowcamp.meteo

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import fr.snowcamp.meteo.navigation.AppLayout

@Composable
@Preview
fun App() {
    MaterialTheme {
        AppLayout()
    }
}
