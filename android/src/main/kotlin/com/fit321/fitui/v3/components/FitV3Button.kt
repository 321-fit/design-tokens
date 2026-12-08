package com.fit321.fitui.v3.components

import androidx.compose.ui.unit.sp
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.dp
import com.fit321.fitui.v3.theme.LocalFitV3Palette
import com.fit321.fitui.v3.tokens.FitV3Geometry
import com.fit321.fitui.v3.tokens.FitV3Type
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape

enum class FitV3ButtonStyle { Primary, Secondary, Destructive, Text }

@Composable
fun FitButton(
    title: String,
    modifier: Modifier = Modifier,
    style: FitV3ButtonStyle = FitV3ButtonStyle.Primary,
    enabled: Boolean = true,
    loading: Boolean = false,
    leading: (@Composable () -> Unit)? = null,
    /** On a card rather than in the footer: 40 tall, 14px words. */
    compact: Boolean = false,
    onClick: () -> Unit,
) {
    val palette = LocalFitV3Palette.current
    val fill: Brush = when (style) {
        FitV3ButtonStyle.Primary -> Brush.verticalGradient(colorStops = palette.ctaStops.toTypedArray())
        FitV3ButtonStyle.Secondary -> SolidColor(palette.secondaryFill)
        FitV3ButtonStyle.Destructive -> SolidColor(palette.textError)
        FitV3ButtonStyle.Text -> SolidColor(Color.Transparent)
    }
    val ink = when (style) {
        FitV3ButtonStyle.Primary -> palette.ctaLabel
        FitV3ButtonStyle.Secondary -> palette.textPrimary
        FitV3ButtonStyle.Destructive -> Color.White
        FitV3ButtonStyle.Text -> palette.textSecondary
    }
    val edge = when (style) {
        FitV3ButtonStyle.Primary -> palette.ctaHighlight
        FitV3ButtonStyle.Secondary -> palette.secondaryBorder
        FitV3ButtonStyle.Destructive -> Color.Transparent
        FitV3ButtonStyle.Text -> Color.Transparent
    }
    // The dark looks spell a disabled CTA out as a glass plate (`.k-cta-white .fit-btn-primary:disabled`):
    // the white button faded to 40% read as a grey slab with a dark label, i.e. still a button.
    val glassDisabled = !enabled && style == FitV3ButtonStyle.Primary && palette.look.isDark
    val fillNow = if (glassDisabled) SolidColor(palette.disabledCtaFill) else fill
    val inkNow = if (glassDisabled) palette.disabledCtaInk else ink
    val edgeNow = if (glassDisabled) Color.Transparent else edge
    val lift = if (style == FitV3ButtonStyle.Primary && !glassDisabled) 12.dp else 0.dp
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(if (compact) FitV3Geometry.compactCtaHeight else FitV3Geometry.footerCtaHeight)
            .alpha(if (enabled || glassDisabled) 1f else 0.4f)
            .then(
                if (lift > 0.dp) {
                    Modifier.shadow(
                        elevation = lift,
                        shape = CircleShape,
                        clip = false,
                        ambientColor = palette.ctaShadow,
                        spotColor = palette.ctaShadow,
                    )
                } else {
                    Modifier
                },
            )
            .clip(CircleShape)
            .background(fillNow, CircleShape)
            .then(
                if (edgeNow == Color.Transparent) Modifier else Modifier.border(1.dp, edgeNow, CircleShape),
            )
            .clickable(enabled = enabled && !loading) { onClick() },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                color = inkNow,
                strokeWidth = 2.dp,
            )
        } else {
            CompositionLocalProvider(LocalContentColor provides inkNow) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    leading?.invoke()
                    Text(
                        text = title,
                        style = if (compact) FitV3Type.rowTitle.copy(fontSize = 14.sp) else FitV3Type.rowTitle,
                        color = inkNow,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

/**
 * One quiet action on a row — Restore, Unblock.
 *
 * Not a [FitButton]: a CTA is the thing the screen is for, and there is one of it. This is an
 * action that belongs to the row it sits on, repeated down a list, and it has to read as
 * smaller than the name beside it.
 */
@Composable
fun FitPillButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val palette = LocalFitV3Palette.current
    val shape = RoundedCornerShape(percent = 50)
    Box(
        modifier = modifier
            .height(FitV3Geometry.pillHeight)
            .clip(shape)
            .border(1.dp, palette.divider, shape)
            .then(if (enabled) Modifier.clickable { onClick() } else Modifier)
            .alpha(if (enabled) 1f else 0.4f)
            .padding(horizontal = 14.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(text = label, style = FitV3Type.pillLabel, color = palette.textPrimary, maxLines = 1)
    }
}
