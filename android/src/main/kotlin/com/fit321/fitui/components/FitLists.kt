package com.fit321.fitui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.vectorResource
import com.fit321.designtokens.R
import com.fit321.fitui.theme.LocalFitTheme
import com.fit321.fitui.tokens.FitColors
import com.fit321.fitui.tokens.FitFont
import com.fit321.fitui.tokens.FitRadius
import com.fit321.fitui.tokens.FitSize
import com.fit321.fitui.tokens.FitSpacing

// ============================================================================
// FitSelectRow — selectable list row
// ============================================================================

enum class FitSelectRowTrailing {
    Chevron,
    Check,
    Toggle,
    None
}

@Composable
fun FitSelectRow(
    label: String,
    isSelected: Boolean,
    icon: ImageVector? = null,
    trailing: FitSelectRowTrailing = FitSelectRowTrailing.Chevron,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) = FitSelectRow(
    label = label,
    isSelected = isSelected,
    trailing = trailing,
    onClick = onClick,
    modifier = modifier,
    leading = {
        if (icon != null) {
            val theme = LocalFitTheme.current
            Icon(icon, null, tint = theme.textSecondary, modifier = Modifier.size(FitSize.iconLg))
        }
    }
)

/** [FitSelectRow] with a caller-supplied leading glyph — see the note on [FitChip]. */
@Composable
fun FitSelectRow(
    label: String,
    isSelected: Boolean,
    trailing: FitSelectRowTrailing = FitSelectRowTrailing.Chevron,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leading: @Composable () -> Unit
) {
    val theme = LocalFitTheme.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(FitRadius.selectRow))
            .then(
                if (isSelected)
                    Modifier
                        .background(
                            FitColors.selectionGradient,
                            RoundedCornerShape(FitRadius.selectRow)
                        )
                        .border(
                            1.dp,
                            FitColors.selectionBorder,
                            RoundedCornerShape(FitRadius.selectRow)
                        )
                else Modifier.background(theme.surfaceHigher)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(FitSpacing.sp3)
    ) {
        leading()
        Text(
            label,
            style = FitFont.body1,
            color = theme.textPrimary,
            modifier = Modifier.weight(1f)
        )
        when (trailing) {
            FitSelectRowTrailing.Chevron ->
                Icon(
                    ImageVector.vectorResource(R.drawable.ic_fit_chevron_right), null, tint = theme.textTertiary,
                    modifier = Modifier.size(FitSize.iconMd)
                )

            FitSelectRowTrailing.Check -> if (isSelected) {
                Box(
                    modifier = Modifier
                        .size(FitSize.selectRowCheck)
                        .clip(RoundedCornerShape(6.dp))
                        .background(FitColors.Teal.t600),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        ImageVector.vectorResource(R.drawable.ic_fit_check),
                        null,
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }

            FitSelectRowTrailing.Toggle, FitSelectRowTrailing.None -> {}
        }
    }
}

// ============================================================================
// FitSettingsCard — icon + title + subtitle + trailing
// Extension: context (settings/location/space), isDefault badge,
// addressOrSubtitle (single-line ellipsised) for non-settings contexts.
// ============================================================================

enum class FitSettingsTrailing {
    Chevron,
    None
}

enum class FitSettingsCardContext {
    Settings,
    Location,
    Space
}

@Composable
fun FitSettingsCard(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    addressOrSubtitle: String? = null,
    context: FitSettingsCardContext = FitSettingsCardContext.Settings,
    isDefault: Boolean = false,
    trailing: FitSettingsTrailing = FitSettingsTrailing.Chevron,
    destructive: Boolean = false,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) = FitSettingsCard(
    title = title,
    subtitle = subtitle,
    addressOrSubtitle = addressOrSubtitle,
    context = context,
    isDefault = isDefault,
    trailing = trailing,
    destructive = destructive,
    onClick = onClick,
    modifier = modifier,
    leading = { tint, size -> Icon(icon, null, tint = tint, modifier = Modifier.size(size)) }
)

/**
 * [FitSettingsCard] with a caller-supplied leading glyph — see the note on [FitChip].
 *
 * The slot is handed the tint and size the row would have used, so a drawable passed in
 * still turns red on a destructive row and still shrinks inside the plate contexts,
 * rather than every caller re-deriving both.
 */
@Composable
fun FitSettingsCard(
    title: String,
    subtitle: String? = null,
    addressOrSubtitle: String? = null,
    context: FitSettingsCardContext = FitSettingsCardContext.Settings,
    isDefault: Boolean = false,
    trailing: FitSettingsTrailing = FitSettingsTrailing.Chevron,
    destructive: Boolean = false,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    leading: @Composable (tint: Color, size: Dp) -> Unit
) {
    val theme = LocalFitTheme.current
    val titleColor = if (destructive) FitColors.error else theme.textPrimary
    val effectiveSubtitle = when (context) {
        FitSettingsCardContext.Location, FitSettingsCardContext.Space -> addressOrSubtitle
            ?: subtitle

        FitSettingsCardContext.Settings -> subtitle
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(FitRadius.settingsCard))
            .background(theme.cardBg)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(FitSpacing.sp3),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(FitSpacing.sp3)
    ) {
        when (context) {
            FitSettingsCardContext.Settings -> leading(titleColor, FitSize.settingsCardIcon)

            FitSettingsCardContext.Location, FitSettingsCardContext.Space ->
                Box(
                    modifier = Modifier
                        .size(FitSize.avatarMd)
                        .clip(RoundedCornerShape(FitRadius.sm))
                        .background(theme.surfaceHigher),
                    contentAlignment = Alignment.Center
                ) {
                    leading(titleColor, FitSize.iconLg)
                }
        }

        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(FitSpacing.sp2)
            ) {
                Text(
                    title,
                    style = FitFont.body1,
                    color = titleColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (isDefault) {
                    FitBadge("Default", FitBadgeStyle.Accent)
                }
            }
            if (effectiveSubtitle != null) {
                val maxLines = if (context == FitSettingsCardContext.Settings) 2 else 1
                Text(
                    effectiveSubtitle,
                    style = FitFont.body2,
                    color = theme.textSecondary,
                    maxLines = maxLines,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        if (trailing == FitSettingsTrailing.Chevron) {
            Icon(
                ImageVector.vectorResource(R.drawable.ic_fit_chevron_right), null, tint = theme.textTertiary,
                modifier = Modifier.size(FitSize.settingsCardChevron)
            )
        }
    }
}

// ============================================================================
// FitParticipant — list row with avatar + name + sub + remove/paid/you states
// Extensions: leading (avatar | icon), trailing (chevron|edit|dot|swipe|none),
// state (default|connected|disconnected|disabled|destructive).
// ============================================================================

enum class FitParticipantPayment {
    Cash,
    Card,

    /**
     * Covered by a session-pack credit. Its own state rather than "paid": the coach has to
     * be able to tell money in their hand from a credit that was spent, or the amount they
     * are chasing counts seats nobody owes for.
     */
    Pack,
    None
}

sealed class FitParticipantLeading {
    /** [imageUrl] is the participant's photo; the initials show while it loads and if it fails. */
    data class Avatar(val initials: String, val imageUrl: String? = null) : FitParticipantLeading()
    data class IconPlate(
        val icon: ImageVector,
        val tone: FitIconPlateTone = FitIconPlateTone.Neutral
    ) : FitParticipantLeading()
}

sealed class FitParticipantTrailing {
    object Chevron : FitParticipantTrailing()
    object Edit : FitParticipantTrailing()
    data class Dot(val color: Color) : FitParticipantTrailing()
    object Swipe : FitParticipantTrailing()
    object None : FitParticipantTrailing()
}

enum class FitParticipantState {
    Default,
    Connected,
    Disconnected,
    Disabled,
    Destructive
}

/**
 * [pendingLabel] marks a participant who was invited and has not answered. It reads as a
 * badge next to the subtitle rather than as another grey line under the name, because on a
 * roster the one thing worth seeing without reading is who is still being waited on.
 *
 * [paymentLabel] overrides the built-in label for [payment]. The enum carries the meaning —
 * cash in hand, a card charge, a credit spent — and the library spells it in English; a
 * consumer that keeps its copy in resources passes its own string and keeps the meaning.
 */
@Composable
fun FitParticipant(
    name: String,
    subtitle: String,
    leading: FitParticipantLeading,
    trailing: FitParticipantTrailing = FitParticipantTrailing.Chevron,
    state: FitParticipantState = FitParticipantState.Default,
    isRemovable: Boolean = false,
    onRemove: (() -> Unit)? = null,
    isPaid: Boolean = false,
    payment: FitParticipantPayment = FitParticipantPayment.None,
    paymentLabel: String? = null,
    pendingLabel: String? = null,
    isYou: Boolean = false,
    onTap: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    /** Quiet text after the name on the same line — e.g. a child's age, "· 9". */
    nameSuffix: String? = null,
) {
    val theme = LocalFitTheme.current

    val nameColor: Color = when {
        isPaid -> theme.textSecondary
        state == FitParticipantState.Destructive -> FitColors.error
        state == FitParticipantState.Disabled -> theme.textTertiary
        else -> theme.textPrimary
    }
    val subtitleColor: Color = when {
        isYou -> FitColors.brandPrimary
        state == FitParticipantState.Destructive -> FitColors.error.copy(alpha = 0.85f)
        else -> theme.textSecondary
    }
    val rowBg: Color = when {
        isYou -> Color.Transparent           // gradient overlays via background brush below
        state == FitParticipantState.Connected -> theme.bgSuccessSubtle
        state == FitParticipantState.Disconnected -> theme.bgWarningSubtle
        state == FitParticipantState.Destructive -> theme.bgErrorSubtle
        else -> Color.Transparent
    }
    val rowRadius =
        if (isYou || state in setOf(
                FitParticipantState.Connected,
                FitParticipantState.Disconnected,
                FitParticipantState.Destructive
            )
        ) FitRadius.md else 0.dp

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(rowRadius))
            .then(
                if (isYou) Modifier.background(
                    FitColors.selectionGradient,
                    RoundedCornerShape(rowRadius)
                )
                else Modifier.background(rowBg)
            )
            .then(
                if (onTap != null && state != FitParticipantState.Disabled)
                    Modifier.clickable(onClick = onTap) else Modifier
            )
            .padding(horizontal = if (isYou) FitSpacing.sp3 else 0.dp, vertical = FitSpacing.sp3)
            .alpha(if (state == FitParticipantState.Disabled) 0.6f else 1f),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(FitSpacing.sp3)
    ) {
        // Leading
        when (val l = leading) {
            is FitParticipantLeading.Avatar ->
                FitAvatar(
                    initials = l.initials,
                    size = FitAvatarSize.Lg,
                    isPaid = isPaid,
                    imageUrl = l.imageUrl
                )

            is FitParticipantLeading.IconPlate ->
                FitIconPlate(icon = l.icon, tone = l.tone, size = FitIconPlateSize.Lg)
        }

        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    name,
                    style = FitFont.body2.copy(fontWeight = FontWeight.Medium),
                    color = nameColor
                )
                if (nameSuffix != null) {
                    Text(
                        " $nameSuffix",
                        style = FitFont.body2.copy(fontWeight = FontWeight.Normal),
                        color = theme.textTertiary,
                        maxLines = 1
                    )
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(FitSpacing.sp1)
            ) {
                Text(subtitle, style = FitFont.caption, color = subtitleColor)
                if (pendingLabel != null) {
                    FitBadge(pendingLabel, FitBadgeStyle.Pending, compact = true)
                }
                val paymentText = paymentLabel ?: when (payment) {
                    FitParticipantPayment.Cash -> "Cash"
                    FitParticipantPayment.Card -> "Card"
                    FitParticipantPayment.Pack -> "Pack"
                    FitParticipantPayment.None -> null
                }
                if (payment != FitParticipantPayment.None && paymentText != null) {
                    FitBadge(paymentText, FitBadgeStyle.Neutral, compact = true)
                }
            }
        }

        // Trailing — explicit remove button takes precedence (legacy support)
        when {
            isRemovable && onRemove != null -> {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(FitColors.error.copy(alpha = 0.1f))
                        .clickable(onClick = onRemove),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_fit_close),
                        contentDescription = null,
                        tint = FitColors.error,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }

            trailing is FitParticipantTrailing.Chevron ->
                Icon(
                    painter = painterResource(R.drawable.ic_fit_chevron_right),
                    contentDescription = null,
                    tint = theme.textTertiary,
                    modifier = Modifier.size(16.dp)
                )

            trailing is FitParticipantTrailing.Edit ->
                Icon(
                    ImageVector.vectorResource(R.drawable.ic_fit_pencil),
                    null,
                    tint = theme.textTertiary,
                    modifier = Modifier.size(16.dp)
                )

            trailing is FitParticipantTrailing.Dot ->
                Box(modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(trailing.color))

            trailing is FitParticipantTrailing.Swipe -> {}
            trailing is FitParticipantTrailing.None -> {}
        }
    }
}

// ============================================================================
// FitChip — tag-like selectable button (now with size enum)
// ============================================================================

enum class FitChipSize(val heightDp: Int) {
    Sm(40),
    Md(48),
    Lg(56)
}

@Composable
fun FitChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    icon: ImageVector? = null,
    size: FitChipSize = FitChipSize.Md,
    modifier: Modifier = Modifier
) = FitChip(
    label = label,
    isSelected = isSelected,
    onClick = onClick,
    size = size,
    modifier = modifier,
    leading = {
        if (icon != null) {
            val theme = LocalFitTheme.current
            Icon(icon, null, tint = theme.textPrimary, modifier = Modifier.size(FitSize.iconMd))
        }
    }
)

/**
 * Chip whose leading glyph is supplied by the caller.
 *
 * The [ImageVector] overload above covers Material glyphs; a host that ships its own
 * drawables (or a tinted image) has nowhere to put them otherwise, and ends up
 * rebuilding the chip to change one icon. Mirrors the `@ViewBuilder icon:` slot the
 * SwiftUI components already take.
 */
@Composable
fun FitChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    size: FitChipSize = FitChipSize.Md,
    modifier: Modifier = Modifier,
    /**
     * Trailing slot, for a chip that carries its own affordance — a scope the caller can drop,
     * a count. Symmetrical with [leading] and for the same reason: without it a host has to
     * rebuild the chip to put one glyph on the other side.
     */
    trailing: (@Composable () -> Unit)? = null,
    leading: @Composable () -> Unit
) {
    val theme = LocalFitTheme.current
    Row(
        modifier = modifier
            .height(size.heightDp.dp)
            .clip(RoundedCornerShape(FitRadius.md))
            .then(
                if (isSelected)
                    Modifier
                        .background(
                            FitColors.selectionGradient,
                            RoundedCornerShape(FitRadius.md)
                        )
                        .border(1.dp, FitColors.selectionBorder, RoundedCornerShape(FitRadius.md))
                else Modifier.background(theme.surfaceHigh)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = FitSpacing.sp3),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(FitSpacing.sp2)
    ) {
        leading()
        val style = if (size == FitChipSize.Sm) FitFont.body2 else FitFont.body1
        Text(label, style = style, color = theme.textPrimary)
        trailing?.invoke()
    }
}

// ============================================================================
// FitSelectionGroup — equal-width chip group, single or multi select
//
// Used for: Personal/Group, Recurring/One-off, payment method (Cash/Card),
// online provider (Zoom/Meet/Custom), etc.
//
// Provide either:
//   selectedSingle + onSelectSingle   (single-select / radio behavior)
//   selectedMulti  + onSelectMulti    (multi-select)
// ============================================================================

@Composable
fun <Option> FitSelectionGroup(
    options: List<Option>,
    label: (Option) -> String,
    modifier: Modifier = Modifier,
    selectedSingle: Option? = null,
    onSelectSingle: ((Option) -> Unit)? = null,
    selectedMulti: Set<Option> = emptySet(),
    onSelectMulti: ((Set<Option>) -> Unit)? = null,
) {
    require((onSelectSingle != null) xor (onSelectMulti != null)) {
        "FitSelectionGroup: provide exactly one of onSelectSingle or onSelectMulti"
    }
    val theme = LocalFitTheme.current

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(FitSpacing.sp2),
    ) {
        options.forEach { option ->
            val isSelected = if (onSelectSingle != null) {
                selectedSingle == option
            } else {
                option in selectedMulti
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(FitRadius.md))
                    .then(
                        if (isSelected)
                            Modifier
                                .background(
                                    FitColors.selectionGradient,
                                    RoundedCornerShape(FitRadius.md)
                                )
                                .border(
                                    1.dp,
                                    FitColors.selectionBorder,
                                    RoundedCornerShape(FitRadius.md)
                                )
                        else Modifier.background(theme.surfaceHigh)
                    )
                    .clickable {
                        if (onSelectSingle != null) {
                            onSelectSingle(option)
                        } else {
                            val current = selectedMulti
                            val next = if (option in current) current - option else current + option
                            onSelectMulti?.invoke(next)
                        }
                    },
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    label(option),
                    style = FitFont.body1,
                    color = theme.textPrimary,
                )
            }
        }
    }
}

// ============================================================================
// FitSegmented — iOS-style segmented control / tab switcher
//
// Equal-width buttons inside a "selection well" container; tapping slides
// selection. Use for screen-mode / filter switching (Archived vs Blocked
// tabs, etc.). Always single-select. For form-input chip groups use
// FitSelectionGroup instead — visual contract differs (chip border on
// selection vs slid pill in a well).
//
// See docs/components.md § FitSegmented.
// ============================================================================

@Composable
fun <Option> FitSegmented(
    options: List<Option>,
    selected: Option,
    onSelectedChange: (Option) -> Unit,
    label: (Option) -> String,
    modifier: Modifier = Modifier,
    count: ((Option) -> Int?)? = null,
) {
    val theme = LocalFitTheme.current

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(FitRadius.md))
            .background(theme.surfaceHigh)
            .padding(FitSpacing.sp1),
        horizontalArrangement = Arrangement.spacedBy(0.dp),
    ) {
        options.forEach { option ->
            val isSelected = option == selected
            val displayText =
                count?.invoke(option)?.let { "${label(option)} ($it)" } ?: label(option)

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(FitRadius.sm))
                    .then(
                        if (isSelected)
                            Modifier.background(
                                FitColors.selectionGradient,
                                RoundedCornerShape(FitRadius.sm)
                            )
                        else Modifier
                    )
                    .clickable { onSelectedChange(option) }
                    .padding(vertical = FitSpacing.sp2),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    displayText,
                    style = FitFont.button2,
                    color = if (isSelected) theme.textOnBrand else theme.textSecondary,
                )
            }
        }
    }
}