package fr.snowcamp.meteo

import androidx.compose.ui.window.ComposeUIViewController
import fr.snowcamp.meteo.di.initKoin

fun MainViewController() = ComposeUIViewController {
    initKoin()
    App()
}
