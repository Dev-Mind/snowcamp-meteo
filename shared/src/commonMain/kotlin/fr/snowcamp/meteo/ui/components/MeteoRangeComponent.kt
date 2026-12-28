package fr.snowcamp.meteo.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import fr.snowcamp.meteo.ui.PhonePreview
import fr.snowcamp.meteo.api.model.MeteoRange
import fr.snowcamp.meteo.ui.components.icons.WmoWeatherCode
import kotlin.math.round

@Composable
fun MeteoRangeComponent(range: MeteoRange) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        RegularText(
            text = range.datetime.removeSuffix(":00"),
            fontWeight = FontWeight.Bold
        )
        WmoWeatherCode.fromName(range.icon).let { icon ->
            Image(
                imageVector = icon.vector,
                contentDescription = icon.name,
                modifier = Modifier.size(40.dp),
            )
        }
        RegularText(
            text = "${range.temp.toDegree()}°",
            fontWeight = FontWeight.Bold
        )

    }
}

private fun Double.toDegree(): Double =
    round((this - 32) / 1.8)

@PhonePreview
@Composable
private fun MeteoRangeComponentPreview() {
    LazyColumn {
        items(24) {
            MeteoRangeComponent(
                MeteoRange(
                datetime = "$it:00:00",
                temp = 57.0,
                icon = "partly-cloudy-day",
                )
            )
        }
    }
}
