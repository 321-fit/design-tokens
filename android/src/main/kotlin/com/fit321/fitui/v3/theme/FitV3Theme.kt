package com.fit321.fitui.v3.theme

import androidx.compose.foundation.text.LocalAutofillHighlightBrush
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import com.fit321.fitui.v3.tokens.FitV3Colors
import com.fit321.fitui.v3.tokens.FitV3Look
import com.fit321.fitui.v3.tokens.FitV3Palette

val LocalFitV3Palette = compositionLocalOf { FitV3Colors.graphite }

/**
 * Whether the rework's look is actually in force. The palette alone cannot answer that — it
 * carries a default so every component can read it — so shared components that must render one
 * way under the shipped theme and another under the rework ask this instead of guessing.
 */
val LocalFitV3Active = compositionLocalOf { false }

@Composable
fun FitV3Theme(
    /** The look already in force around it, unless a screen pins its own. */
    look: FitV3Look = LocalFitV3Palette.current.look,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalFitV3Palette provides FitV3Colors.of(look),
        LocalFitV3Active provides true,
        LocalAutofillHighlightBrush provides SolidColor(Color.Transparent),
    ) {
        content()
    }
}

object FitV3 {
    val palette: FitV3Palette
        @Composable get() = LocalFitV3Palette.current

    val look: FitV3Look
        @Composable get() = LocalFitV3Palette.current.look
}
