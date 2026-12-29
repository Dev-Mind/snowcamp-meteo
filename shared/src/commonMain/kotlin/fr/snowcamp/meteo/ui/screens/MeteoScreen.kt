package fr.snowcamp.meteo.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import fr.snowcamp.meteo.ui.PhonePreview
import fr.snowcamp.meteo.api.model.MeteoForecast
import fr.snowcamp.meteo.api.model.MeteoRange
import fr.snowcamp.meteo.ui.components.ButtonComponent
import fr.snowcamp.meteo.ui.components.ButtonType
import fr.snowcamp.meteo.ui.components.FormFieldComponent
import fr.snowcamp.meteo.ui.components.MeteoRangeComponent
import fr.snowcamp.meteo.ui.components.TitleLevel2
import fr.snowcamp.meteo.ui.components.TitleLevel3
import fr.snowcamp.meteo.ui.components.formatLocalized
import fr.snowcamp.meteo.ui.components.icons.Refresh
import kotlinx.datetime.LocalDate
import kotlinx.datetime.format
import meteo.shared.generated.resources.Res
import meteo.shared.generated.resources.city_name
import meteo.shared.generated.resources.menu_meteo
import org.jetbrains.compose.resources.stringResource

@Composable
fun MeteoScreen(
    screenState: MeteoScreenState = MeteoScreenState.Loading,
    updateCityName: (String) -> Unit = {},
    refreshMeteo: () -> Unit = {}
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TitleLevel2(
            text = stringResource(Res.string.menu_meteo),
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FormFieldComponent(
                label = stringResource(Res.string.city_name),
                value = if (screenState is MeteoScreenState.Success) screenState.city else "",
                modifier = Modifier.weight(4f),
                onValueChange = {
                     updateCityName(it)
                },
            )
            ButtonComponent(
                icon = Refresh,
                buttonType = ButtonType.SECONDARY,
                text = "",
                modifier = Modifier.weight(1f),
                onClick = {
                    refreshMeteo()
                },
            )
        }

        if (screenState is MeteoScreenState.Success) {
            // Show meteo forecast
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    TitleLevel3(
                        text = screenState.forecast.day.formatLocalized()
                    )
                }
                items(screenState.forecast.ranges) { range ->
                    MeteoRangeComponent(range)
                }
            }
        }
    }
}

@Composable
@PhonePreview
private fun MeteoScreenPreviewLoading() {
    MeteoScreen(screenState = MeteoScreenState.Loading)
}

@Composable
@PhonePreview
private fun MeteoScreenPreview() {
    MeteoScreen(
        screenState = MeteoScreenState.Success(
            city = "Paris",
            forecast = MeteoForecast(
                day = LocalDate(2027, 1, 10),
                ranges = listOf(
                    MeteoRange(
                        temp = 5.5,
                        datetime = "06:00:00",
                        icon = "Sunny",
                    )
                )
            )
        )
    )
}
