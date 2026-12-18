package fr.snowcamp.meteo.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import fr.snowcamp.meteo.PhonePreview
import fr.snowcamp.meteo.services.Greeting
import fr.snowcamp.meteo.theme.AppColor
import meteo.shared.generated.resources.Res
import meteo.shared.generated.resources.logo
import meteo.shared.generated.resources.welcome
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.stringResource

@Composable
@PhonePreview
fun HomeImageComponent(showContent: Boolean = true) {
    AnimatedVisibility(showContent) {
        val greeting = remember { Greeting().greet() }
        Column(
            modifier = Modifier.fillMaxWidth().background(AppColor.SecondaryColor),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(imageResource(Res.drawable.logo), null)
            Row(
                modifier = Modifier.fillMaxWidth().background(Color.White),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center
            ) {
                Image(imageVector = SkiingIcon, contentDescription = null, modifier = Modifier.weight(0.1f))
                RegularText(stringResource(Res.string.welcome, greeting))
            }

        }
    }
}
