package fr.snowcamp.meteo.di

import com.devmind.meteo.kmp.config.BuildConfig
import fr.snowcamp.meteo.api.WeatherApiClient
import fr.snowcamp.meteo.api.WeatherRepository
import fr.snowcamp.meteo.services.Greeting
import fr.snowcamp.meteo.ui.screens.MeteoScreenViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val sharedModule = module {
    single { Greeting() }

    single { WeatherApiClient(BuildConfig.WEATHER_API_KEY) }
    single { WeatherRepository(get()) }

    viewModelOf(::MeteoScreenViewModel)
}
