package com.fit321.fitui.v3.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.draw.shadow
import com.fit321.fitui.v3.theme.LocalFitV3Palette

@Composable
fun Modifier.fitV3Surface(
    shape: Shape,
    fill: Color? = null,
    brush: Brush? = null,
    hairline: Color? = null,
): Modifier {
    val palette = LocalFitV3Palette.current
    val body = fill ?: palette.surface
    val edge = hairline ?: palette.surfaceHairline
    // `0 1px 2px rgba(18,22,26,0.06), 0 8px 24px rgba(18,22,26,0.07)` — a wide soft lift, not
    // the old 3dp card shadow, so 80% glass cards float on the light canvas without a hard edge.
    val lifted = if (palette.surfaceLifted && brush == null) {
        this.shadow(elevation = 8.dp, shape = shape, clip = false, ambientColor = LIFT_AMBIENT, spotColor = LIFT_SPOT)
    } else {
        this
    }
    val highlight = palette.surfaceHighlight
    return lifted
        .then(if (brush != null) Modifier.background(brush, shape) else Modifier.background(body, shape))
        .then(
            when {
                edge != Color.Transparent -> Modifier.border(1.dp, edge, shape)
                // The glass card's top edge catches the light: a 1px white line that fades out.
                highlight != Color.Transparent && brush == null -> Modifier.border(
                    1.dp,
                    Brush.verticalGradient(0f to highlight, 1f to Color.Transparent, startY = 0f, endY = HIGHLIGHT_FADE_PX),
                    shape,
                )
                else -> Modifier
            },
        )
}

private val LIFT_AMBIENT = Color(0x1F12161A)
private val LIFT_SPOT = Color(0x2E12161A)
private const val HIGHLIGHT_FADE_PX = 6f
