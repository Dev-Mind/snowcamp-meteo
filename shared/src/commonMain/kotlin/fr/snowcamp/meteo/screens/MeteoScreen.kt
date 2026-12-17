package fr.snowcamp.meteo.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import fr.snowcamp.meteo.theme.Typography
import meteo.shared.generated.resources.Res
import meteo.shared.generated.resources.menu_meteo
import org.jetbrains.compose.resources.stringResource

@Composable
@Preview(showBackground = true)
fun MeteoScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(Res.string.menu_meteo),
            fontFamily = Typography.titleFont(),
            fontSize = 24.sp,
        )
    }
}
