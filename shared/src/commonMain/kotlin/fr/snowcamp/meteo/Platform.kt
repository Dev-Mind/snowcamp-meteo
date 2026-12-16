package fr.snowcamp.meteo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
