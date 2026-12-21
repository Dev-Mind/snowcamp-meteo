package fr.snowcamp.meteo.di

import fr.snowcamp.meteo.services.Greeting
import org.koin.dsl.module

val sharedModule = module {
    single { Greeting() }
}
