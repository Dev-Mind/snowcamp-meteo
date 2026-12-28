package fr.snowcamp.meteo.api

import fr.snowcamp.meteo.api.model.MeteoForecast
import fr.snowcamp.meteo.api.model.MeteoRange
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

class WeatherRepository(private val apiClient: WeatherApiClient) {

    suspend fun getWeather(city: String): MeteoForecast =
        apiClient
            .getWeather(city)
            .days
            .firstOrNull()
            ?.let {
                MeteoForecast(
                    day = Instant
                        .fromEpochSeconds(it.datetimeEpoch)
                        .toLocalDateTime(TimeZoneContext.System.currentTimeZone())
                        .date,
                    ranges = it.hours.map { hour ->
                        MeteoRange(
                            temp = hour.temp,
                            datetime = hour.datetime,
                            icon = hour.icon
                        )
                    }
                )
            }
            ?: MeteoForecast.empty()
}
