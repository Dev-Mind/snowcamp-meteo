package fr.snowcamp.meteo.ui.components.icons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import fr.snowcamp.meteo.ui.PhonePreview

enum class WmoWeatherCode(val vector: ImageVector, val names: List<String>) {
    SUNNY(Sunny, listOf("clear-day", "clear-night")),
    MAINLY_SUNNY(MainlySunny, emptyList()),
    PARTLY_CLOUDY(
        PartlyCloudy,
        listOf("partly-cloudy-day", "partly-cloudy-night")
    ),
    CLOUDY(Cloudy, listOf("cloudy")),
    FOGGY(Smog, listOf("fog")),
    RIME_FOG(Smog, emptyList()),
    LIGHT_DRIZZLE(Drizzle, emptyList()),
    DRIZZLE(Drizzle, emptyList()),
    HEAVY_DRIZZLE(Drizzle, emptyList()),
    LIGHT_FREEZING_DRIZZLE(FreezingDrizzle, emptyList()),
    FREEZING_DRIZZLE(FreezingDrizzle, emptyList()),
    LIGHT_RAIN(Drizzle, emptyList()),
    RAIN(Rain, listOf("rain")),
    HEAVY_RAIN(HeavyRain, emptyList()),
    LIGHT_FREEZING_RAIN(Drizzle, emptyList()),
    FREEZING_RAIN(Rain, emptyList()),
    LIGHT_SNOW(Snow, emptyList()),
    SNOW(Snow, listOf("snow")),
    HEAVY_SNOW(HeavySnow, emptyList()),
    SNOW_GRAINS(Snow, emptyList()),
    LIGHT_SHOWERS(Rain, emptyList()),
    SHOWERS(HeavyRain, listOf("showers-day", "showers-night")),
    HEAVY_SHOWERS(HeavyRain, emptyList()),
    LIGHT_SNOW_SHOWERS(HeavyRain, emptyList()),
    SNOW_SHOWERS(HeavyRain, listOf("snow-showers-day", "snow-showers-night")),
    THUNDERSTORM(
        Storm,
        listOf("thunder-rain", "thunder-showers-day", "thunder-showers-night")
    ),
    LIGHT_THUNDERSTORMS_WITH_HAIL(Storm, emptyList()),
    WIND(Wind, listOf("wind")),
    THUNDERSTORM_WITH_HAIL(Storm, emptyList());

    companion object {
        fun fromName(name: String): WmoWeatherCode {
            return entries.firstOrNull { it.names.contains(name) } ?: MAINLY_SUNNY
        }
    }
}


@PhonePreview
@Composable
private fun WmoWeatherCodePreview() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        items(WmoWeatherCode.entries) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(it.name)
                Icon(
                    imageVector = it.vector,
                    contentDescription = it.name,
                    modifier = Modifier.size(60.dp)
                )
            }
        }
    }

}
