package fr.snowcamp.meteo.ui.components.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Refresh: ImageVector
    get() {
        if (_ArrowRotateLeftSolidFull != null) {
            return _ArrowRotateLeftSolidFull!!
        }
        _ArrowRotateLeftSolidFull = ImageVector.Builder(
            name = "ArrowRotateLeftSolidFull",
            defaultWidth = 640.dp,
            defaultHeight = 640.dp,
            viewportWidth = 640f,
            viewportHeight = 640f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(320f, 128f)
                curveTo(263.2f, 128f, 212.1f, 152.7f, 176.9f, 192f)
                lineTo(224f, 192f)
                curveTo(241.7f, 192f, 256f, 206.3f, 256f, 224f)
                curveTo(256f, 241.7f, 241.7f, 256f, 224f, 256f)
                lineTo(96f, 256f)
                curveTo(78.3f, 256f, 64f, 241.7f, 64f, 224f)
                lineTo(64f, 96f)
                curveTo(64f, 78.3f, 78.3f, 64f, 96f, 64f)
                curveTo(113.7f, 64f, 128f, 78.3f, 128f, 96f)
                lineTo(128f, 150.7f)
                curveTo(174.9f, 97.6f, 243.5f, 64f, 320f, 64f)
                curveTo(461.4f, 64f, 576f, 178.6f, 576f, 320f)
                curveTo(576f, 461.4f, 461.4f, 576f, 320f, 576f)
                curveTo(233f, 576f, 156.1f, 532.6f, 109.9f, 466.3f)
                curveTo(99.8f, 451.8f, 103.3f, 431.9f, 117.8f, 421.7f)
                curveTo(132.3f, 411.5f, 152.2f, 415.1f, 162.4f, 429.6f)
                curveTo(197.2f, 479.4f, 254.8f, 511.9f, 320f, 511.9f)
                curveTo(426f, 511.9f, 512f, 425.9f, 512f, 319.9f)
                curveTo(512f, 213.9f, 426f, 128f, 320f, 128f)
                close()
            }
        }.build()

        return _ArrowRotateLeftSolidFull!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRotateLeftSolidFull: ImageVector? = null

