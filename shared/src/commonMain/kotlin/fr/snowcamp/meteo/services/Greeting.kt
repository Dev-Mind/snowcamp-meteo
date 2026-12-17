package fr.snowcamp.meteo.services

import fr.snowcamp.meteo.getPlatform

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return sayHello(platform.name)
    }
}
