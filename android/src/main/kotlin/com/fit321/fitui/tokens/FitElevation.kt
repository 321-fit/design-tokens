package com.fit321.fitui.tokens

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.fit321.fitui.v3.components.fitV3Lift
import androidx.compose.ui.graphics.Shape
import com.fit321.fitui.theme.LocalFitTheme
import com.fit321.fitui.theme.fitIsLight

/**
 * Kotlin Compose mirror of design-tokens/tokens/elevation.json — same role as [FitColors] for
 * colours. The generated output is a CSS box-shadow STRING, which Compose's `Modifier.shadow`
 * (elevation-dp + colours) can't consume, so the values are mirrored here by hand; keep in sync
 * with elevation.json when it changes.
 */
object FitElevation {

    /**
     * `elevation.2` — the card edge. Light = the v3 lift, drawn only outside the shape: the light
     * theme's cards are 80% glass (#264), and a Compose `shadow()` under them read as a grey slab
     * inside every card. Dark = none — the edge comes from the surface step.
     */
    fun Modifier.fitCardElevation(isLight: Boolean, shape: Shape): Modifier =
        if (isLight) this.fitV3Lift(shape) else this
}

/**
 * Composable convenience over [FitElevation.fitCardElevation] — reads the theme to decide
 * light vs dark, so call sites don't repeat the `isLight` check. Apply
 * `Modifier.fitCardElevation(shape)` to any card container that sits on the screen background.
 */
@Composable
fun Modifier.fitCardElevation(shape: Shape = RoundedCornerShape(FitRadius.card)): Modifier {
    val isLight = fitIsLight()
    return with(FitElevation) { this@fitCardElevation.fitCardElevation(isLight, shape) }
}
