package fr.snowcamp.meteo.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import fr.snowcamp.meteo.theme.AppColor
import fr.snowcamp.meteo.theme.Typography
import meteo.shared.generated.resources.Res
import meteo.shared.generated.resources.logo
import meteo.shared.generated.resources.menu_meteo
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.stringResource

@Composable
@Preview(showBackground = true)
fun MeteoScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.background(AppColor.SecondaryColor).fillMaxWidth()
        ) {
            Image(
                bitmap = imageResource(Res.drawable.logo),
                contentDescription = stringResource(Res.string.menu_meteo),
                modifier = Modifier.align(Alignment.Center)
            )
        }
        Text(
            text = stringResource(Res.string.menu_meteo),
            fontFamily = Typography.titleFont(),
            fontSize = 24.sp,
        )
    }
}
