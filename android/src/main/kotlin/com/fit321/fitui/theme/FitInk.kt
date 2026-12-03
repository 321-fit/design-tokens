package com.fit321.fitui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import com.fit321.fitui.tokens.FitColors
import com.fit321.fitui.v3.theme.LocalFitV3Palette

/**
 * The accents as the current v3 look draws them, for the pre-v3 components (#264). Light moves
 * each one step darker so text and small marks hold contrast on its white glass; the dark looks
 * keep the bright ones, so nothing changes outside the light theme.
 */
object FitInk {
    val teal: Color @Composable @ReadOnlyComposable get() = LocalFitV3Palette.current.accent

    /** Where the dark looks used teal-600; light has one teal, 700. */
    val tealDeep: Color
        @Composable @ReadOnlyComposable get() = LocalFitV3Palette.current.let {
            if (it.look.isDark) FitColors.Teal.t600 else it.accent
        }

    val blue: Color @Composable @ReadOnlyComposable get() = LocalFitV3Palette.current.accentBlue

    val red: Color @Composable @ReadOnlyComposable get() = LocalFitV3Palette.current.danger

    val yellow: Color @Composable @ReadOnlyComposable get() = LocalFitV3Palette.current.warningInk

    val yellowDeep: Color
        @Composable @ReadOnlyComposable get() = LocalFitV3Palette.current.let {
            if (it.look.isDark) FitColors.Yellow.y600 else it.perimeterAttention
        }
}
