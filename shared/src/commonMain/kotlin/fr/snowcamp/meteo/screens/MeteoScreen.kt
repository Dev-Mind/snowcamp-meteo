package fr.snowcamp.meteo.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import fr.snowcamp.meteo.PhonePreview
import fr.snowcamp.meteo.components.TitleLevel2
import fr.snowcamp.meteo.components.TitleLevel3
import meteo.shared.generated.resources.Res
import meteo.shared.generated.resources.menu_meteo
import org.jetbrains.compose.resources.stringResource

@Composable
@PhonePreview
fun MeteoScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TitleLevel2(
            text = stringResource(Res.string.menu_meteo),
        )
    }
}
