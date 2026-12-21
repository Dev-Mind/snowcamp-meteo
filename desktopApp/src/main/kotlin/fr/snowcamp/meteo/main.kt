package fr.snowcamp.meteo

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import fr.snowcamp.meteo.di.initKoin

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "meteo",
    ) {
        initKoin()
        App()
    }
}
