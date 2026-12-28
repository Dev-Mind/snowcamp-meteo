package fr.snowcamp.meteo.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val SkiingIcon: ImageVector
    get() {
        if (_PersonSkiingNordicSolidFull != null) {
            return _PersonSkiingNordicSolidFull!!
        }
        _PersonSkiingNordicSolidFull = ImageVector.Builder(
            name = "PersonSkiingNordicSolidFull",
            defaultWidth = 640.dp,
            defaultHeight = 640.dp,
            viewportWidth = 640f,
            viewportHeight = 640f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(456.8f, 80f)
                curveTo(487.7f, 80f, 512.8f, 105.1f, 512.8f, 136f)
                curveTo(512.8f, 166.9f, 487.7f, 192f, 456.8f, 192f)
                curveTo(425.9f, 192f, 400.8f, 166.9f, 400.8f, 136f)
                curveTo(400.8f, 105.1f, 425.9f, 80f, 456.8f, 80f)
                close()
                moveTo(556.6f, 273.7f)
                curveTo(564.2f, 288.9f, 558.5f, 307.3f, 544f, 315.7f)
                lineTo(544f, 496f)
                lineTo(512f, 496f)
                lineTo(512f, 331.8f)
                lineTo(501.9f, 336.8f)
                curveTo(474.5f, 350.5f, 441.2f, 342.9f, 422.5f, 318.6f)
                lineTo(402.9f, 293.1f)
                lineTo(363.4f, 361.9f)
                lineTo(388.2f, 374.3f)
                curveTo(417.7f, 389f, 431.1f, 423.8f, 419.3f, 454.5f)
                lineTo(391.1f, 527.9f)
                lineTo(540.5f, 527.9f)
                curveTo(548.4f, 527.9f, 556.1f, 525.6f, 562.7f, 521.2f)
                lineTo(570.6f, 515.9f)
                curveTo(581.6f, 508.5f, 596.5f, 511.5f, 603.9f, 522.6f)
                curveTo(611.3f, 533.7f, 608.3f, 548.5f, 597.2f, 555.9f)
                lineTo(589.3f, 561.2f)
                curveTo(575f, 570.9f, 558f, 576f, 540.6f, 576f)
                lineTo(351.5f, 576f)
                curveTo(351f, 576f, 350.5f, 576f, 350f, 576f)
                lineTo(56f, 576f)
                curveTo(42.7f, 576f, 32f, 565.3f, 32f, 552f)
                curveTo(32f, 538.7f, 42.7f, 528f, 56f, 528f)
                lineTo(144f, 528f)
                curveTo(144f, 519.8f, 147.1f, 511.6f, 153.4f, 505.4f)
                lineTo(227.5f, 431.3f)
                lineTo(237.7f, 395.4f)
                curveTo(249f, 413.7f, 265.4f, 429.2f, 286.1f, 439.6f)
                lineTo(290.9f, 442f)
                lineTo(289f, 448.8f)
                curveTo(286f, 459.3f, 280.4f, 468.8f, 272.7f, 476.5f)
                lineTo(221.2f, 528f)
                lineTo(322.5f, 528f)
                lineTo(359.6f, 431.6f)
                lineTo(304f, 403.8f)
                curveTo(262.4f, 383f, 247.3f, 331f, 271.3f, 291.1f)
                lineTo(309f, 228.4f)
                lineTo(281.3f, 220.7f)
                curveTo(272.3f, 218.2f, 263.2f, 223.9f, 261.3f, 233f)
                lineTo(255.4f, 262.3f)
                curveTo(252.3f, 277.9f, 238.3f, 288.6f, 222.9f, 288f)
                lineTo(92.9f, 496f)
                lineTo(55.2f, 496f)
                lineTo(195.8f, 271f)
                curveTo(192.4f, 264.7f, 191.2f, 257.2f, 192.7f, 249.7f)
                lineTo(198.6f, 220.4f)
                curveTo(207.7f, 174.8f, 253.7f, 146.6f, 298.5f, 159f)
                lineTo(331f, 168f)
                curveTo(377.7f, 181f, 419f, 208.8f, 448.6f, 247.3f)
                lineTo(473.5f, 279.6f)
                lineTo(513.9f, 259.4f)
                curveTo(529.7f, 251.5f, 548.9f, 257.9f, 556.8f, 273.7f)
                close()
            }
        }.build()

        return _PersonSkiingNordicSolidFull!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSkiingNordicSolidFull: ImageVector? = null

