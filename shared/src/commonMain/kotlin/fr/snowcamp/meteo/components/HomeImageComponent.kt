package fr.snowcamp.meteo.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import fr.snowcamp.meteo.services.Greeting
import meteo.shared.generated.resources.Res
import meteo.shared.generated.resources.compose_multiplatform
import meteo.shared.generated.resources.logo
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.painterResource

@Composable
@Preview(showBackground = true)
fun HomeImageComponent(showContent: Boolean = true) {
    AnimatedVisibility(showContent) {
        val greeting = remember { Greeting().greet() }
        Column(
            modifier = Modifier.fillMaxWidth().background(Color(0xFF2E2841)),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(imageResource(Res.drawable.logo), null)
            Row(
                modifier = Modifier.fillMaxWidth().background(Color.White),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center
            ) {
                Image(imageVector = SkiingIcon, contentDescription = null, modifier = Modifier.weight(0.1f))
                Text("Compose: $greeting")
            }

        }
    }
}
