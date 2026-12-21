package fr.snowcamp.meteo.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import fr.snowcamp.meteo.PhonePreview
import fr.snowcamp.meteo.components.ButtonComponent
import fr.snowcamp.meteo.components.DescriptionText
import fr.snowcamp.meteo.components.HomeImageComponent
import fr.snowcamp.meteo.components.TitleLevel2
import fr.snowcamp.meteo.services.Greeting
import meteo.shared.generated.resources.Res
import meteo.shared.generated.resources.click_me
import meteo.shared.generated.resources.home_intro
import meteo.shared.generated.resources.home_title
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject


@Composable
@PhonePreview
fun HomeScreen() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        val greetingService = koinInject<Greeting>()
        val greeting = remember { greetingService.greet() }

        Column(
            modifier = Modifier
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            TitleLevel2(
                text = stringResource(Res.string.home_title),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            DescriptionText(
                text = stringResource(Res.string.home_intro),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            ButtonComponent(
                text = stringResource(Res.string.click_me),
                onClick = { showContent = !showContent },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            HomeImageComponent(showContent = showContent, greeting = greeting)
        }
    }
}
