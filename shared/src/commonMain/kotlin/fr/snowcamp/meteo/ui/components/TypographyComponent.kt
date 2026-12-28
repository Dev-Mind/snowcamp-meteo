package fr.snowcamp.meteo.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import fr.snowcamp.meteo.ui.PhonePreview
import fr.snowcamp.meteo.ui.theme.AppColor
import fr.snowcamp.meteo.ui.theme.FontType
import fr.snowcamp.meteo.ui.theme.Typography


@Composable
fun TitleLevel1(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = AppColor.TextColor,
    fontWeight: FontWeight? = null,
) = CustomText(
    fontType = FontType.H1,
    text = text,
    color = color,
    fontWeight = fontWeight,
    modifier = modifier
)

@Composable
fun TitleLevel2(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = AppColor.TextColor,
    fontWeight: FontWeight? = null,
) = CustomText(
    fontType = FontType.H2,
    text = text,
    color = color,
    fontWeight = fontWeight,
    modifier = modifier
)

@Composable
fun TitleLevel3(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = AppColor.TextColor,
    fontWeight: FontWeight? = null,
) = CustomText(
    fontType = FontType.H3,
    text = text,
    color = color,
    fontWeight = fontWeight,
    modifier = modifier
)

@Composable
fun RegularText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = AppColor.TextColor,
    fontWeight: FontWeight? = null,
) = CustomText(
    fontType = FontType.Regular,
    text = text,
    color = color,
    fontWeight = fontWeight,
    modifier = modifier
)

@Composable
fun DescriptionText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = AppColor.TextColor,
    fontWeight: FontWeight? = null,
) = CustomText(
    fontType = FontType.Description,
    text = text,
    color = color,
    fontWeight = fontWeight,
    modifier = modifier
)

@Composable
fun MinusText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = AppColor.TextColor,
    fontWeight: FontWeight? = null,
) = CustomText(
    fontType = FontType.Minus,
    text = text,
    color = color,
    fontWeight = fontWeight,
    modifier = modifier
)

@Composable
private fun CustomText(
    fontType: FontType,
    text: String,
    modifier: Modifier = Modifier,
    color: Color = AppColor.TextColor,
    fontWeight: FontWeight? = null,
) = Text(
    text = text,
    modifier = modifier,
    color = color,
    style =
        Typography.fontSizes[fontType]!!.let {
            TextStyle(
                textAlign = TextAlign.Center,
                fontSize = it.size,
                lineHeight = it.line,
                fontFamily =
                    when (fontType) {
                        FontType.H1, FontType.H2, FontType.H3 -> Typography.titleFont(fontWeight)
                        else -> Typography.defaultFont(fontWeight)
                    },
            )
        },
)

@PhonePreview
@Composable
private fun TyposPreview() {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        TitleLevel1("Bienvenue")
        TitleLevel2("Bienvenue")
        TitleLevel3("Bienvenue")
        RegularText("Bienvenue")
        RegularText("Bienvenue", fontWeight = FontWeight.Bold)
        DescriptionText("Bienvenue")
        MinusText("Bienvenue")
    }
}
