package fr.snowcamp.meteo.di

import org.koin.core.KoinApplication
import org.koin.core.context.startKoin

private var isKoinStarted = false

fun initKoin(appDeclaration: KoinApplication.() -> Unit = {}) {
    if (!isKoinStarted) {
        startKoin {
            appDeclaration()
            modules(sharedModule)
        }
        isKoinStarted = true
    }
}
