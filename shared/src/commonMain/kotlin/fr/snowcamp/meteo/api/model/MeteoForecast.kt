package fr.snowcamp.meteo.api.model

import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock

data class MeteoForecast(
    val day: LocalDate,
    val ranges: List<MeteoRange>
) {
    companion object {
        fun empty(): MeteoForecast =
            MeteoForecast(
                day = Clock.System.now()
                    .toLocalDateTime(TimeZoneContext.System.currentTimeZone())
                    .date,
                ranges = emptyList()
            )
    }
}
