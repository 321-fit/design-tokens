package com.fit321.fitui.v3.components

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.addOutline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.nativePaint
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.draw.drawBehind
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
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
    val lifted = if (palette.surfaceLifted && brush == null) this.fitV3Lift(shape) else this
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

private const val HIGHLIGHT_FADE_PX = 6f

/**
 * `0 1px 2px rgba(18,22,26,0.06), 0 8px 24px rgba(18,22,26,0.07)` — light's lift, drawn only
 * *outside* the shape. A Compose `shadow()` paints under the whole body, and through an 80%
 * glass card that reads as a grey slab inside it; CSS `box-shadow` never shows under the card.
 */
fun Modifier.fitV3Lift(shape: Shape): Modifier = drawBehind {
    val outline = shape.createOutline(size, layoutDirection, this)
    val path = Path().apply { addOutline(outline) }
    drawIntoCanvas { canvas ->
        canvas.save()
        canvas.clipPath(path, ClipOp.Difference)
        LIFT_LAYERS.forEach { layer ->
            val paint = Paint().apply {
                color = Color.Transparent
                nativePaint.setShadowLayer(layer.blur.toPx(), 0f, layer.dy.toPx(), layer.color.toArgb())
            }
            canvas.drawPath(path, paint)
        }
        canvas.restore()
    }
}

private class LiftLayer(val dy: Dp, val blur: Dp, val color: Color)

private val LIFT_LAYERS = listOf(
    LiftLayer(dy = 1.dp, blur = 2.dp, color = Color(0x0F12161A)),
    LiftLayer(dy = 8.dp, blur = 24.dp, color = Color(0x1212161A)),
)
