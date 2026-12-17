package fr.snowcamp.meteo.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import meteo.shared.generated.resources.Luciole_Bold
import meteo.shared.generated.resources.Luciole_Regular
import meteo.shared.generated.resources.Res
import org.jetbrains.compose.resources.Font

object Typography {

    @Composable
    fun titleFont(weight: FontWeight? = FontWeight.Bold) =
        FontFamily(Font(Res.font.Luciole_Bold, weight ?: FontWeight.Bold))

    @Composable
    fun defaultFont(weight: FontWeight? = FontWeight.Normal) =
        FontFamily(Font(Res.font.Luciole_Regular, weight ?: FontWeight.Normal))


}

@Composable
@Preview(showBackground = true)
private fun FontPreview() {
    Column {
        Text(
            text = "Title Font",
            fontFamily = Typography.titleFont(),
            fontSize = 24.sp,
            color = AppColor.PrimaryColor
        )
        Text(
            text = "Default Font",
            fontFamily = Typography.defaultFont(),
            fontSize = 16.sp
        )
    }
}
