package com.fit321.fitui.v3.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.fit321.designtokens.R
import com.fit321.fitui.v3.theme.LocalFitV3Palette
import com.fit321.fitui.v3.tokens.FitV3Colors
import com.fit321.fitui.v3.tokens.FitV3Geometry

@Composable
fun FitThinProgress(
    fraction: Float,
    modifier: Modifier = Modifier,
    tone: FitV3Tone = FitV3Tone.Income,
) {
    val palette = LocalFitV3Palette.current
    val shape = RoundedCornerShape(percent = 50)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(FitV3Geometry.progressBarHeight)
            .clip(shape)
            .background(palette.divider),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(fraction.coerceIn(0f, 1f))
                .height(FitV3Geometry.progressBarHeight)
                .clip(shape)
                .background(tone.ink(palette)),
        )
    }
}

/**
 * `.cd-sp-thumb` — a row's 56px picture of the clip the athlete sent, the play glyph on it. With
 * no clip ([hasClip] false) the athlete only marked it done, and the tile says so with a check.
 */
@Composable
fun FitClipThumb(
    hasClip: Boolean,
    modifier: Modifier = Modifier,
    poster: (@Composable () -> Unit)? = null,
) {
    val palette = LocalFitV3Palette.current
    val shape = RoundedCornerShape(FitV3Geometry.leadingPlateRadius)
    Box(
        modifier = modifier
            .size(FitV3Geometry.clipThumb)
            .clip(shape)
            .background(if (hasClip) palette.clipPoster else palette.raised, shape),
        contentAlignment = Alignment.Center,
    ) {
        if (!hasClip) {
            Icon(
                painter = painterResource(R.drawable.ic_fit_check),
                contentDescription = null,
                tint = palette.textTertiary,
                modifier = Modifier.size(18.dp),
            )
            return@Box
        }
        poster?.invoke()
        Box(modifier = Modifier.fillMaxSize().background(FitV3Colors.clipThumbScrim))
        Icon(
            painter = painterResource(R.drawable.ic_fit_play),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(18.dp),
        )
    }
}
