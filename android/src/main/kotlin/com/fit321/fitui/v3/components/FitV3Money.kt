package com.fit321.fitui.v3.components

import androidx.compose.foundation.text.input.TextFieldLineLimits
import com.fit321.fitui.text.rememberSyncedTextFieldState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.fillMaxHeight
import com.fit321.fitui.v3.tokens.FitV3Geometry
import com.fit321.fitui.tokens.FitColors
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.fit321.fitui.v3.theme.LocalFitV3Palette
import com.fit321.fitui.v3.tokens.FitV3Type
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.LocalContentColor

data class FitMoneyFact(
    val value: String,
    val label: String,
    /** Money the person owes reads in the error ink, as the headline does when it is [due]. */
    val due: Boolean = false,
    /** A fact that opens its own list — owed, booked — instead of the widget's whole target. */
    val onClick: (() -> Unit)? = null,
)

@Composable
fun FitMoneyWidget(
    amount: String,
    modifier: Modifier = Modifier,
    badge: (@Composable () -> Unit)? = null,
    context: String? = null,
    due: Boolean = false,
    leading: (@Composable () -> Unit)? = null,
    facts: List<FitMoneyFact> = emptyList(),
    trailing: (@Composable () -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    val palette = LocalFitV3Palette.current
    Column(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
            .padding(20.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top,
        ) {
            if (leading != null) {
                Box(modifier = Modifier.padding(top = 8.dp)) { leading() }
            }
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = amount,
                        style = FitV3Type.moneyHeadline,
                        color = if (due) palette.textError else palette.textPrimary,
                    )
                    badge?.invoke()
                }
                if (context != null) {
                    Text(
                        text = context,
                        style = FitV3Type.rowSub,
                        color = palette.textTertiary,
                        modifier = Modifier.padding(top = 2.dp),
                    )
                }
            }
            if (trailing != null) {
                Box(modifier = Modifier.padding(top = 8.dp)) {
                    CompositionLocalProvider(LocalContentColor provides palette.textTertiary) { trailing() }
                }
            }
        }
        if (facts.isNotEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 14.dp, bottom = 12.dp)
                    .height(1.dp)
                    .background(palette.divider),
            )
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                facts.forEach { fact ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .then(if (fact.onClick != null) Modifier.clickable { fact.onClick.invoke() } else Modifier),
                    ) {
                        Text(
                            text = fact.value,
                            style = FitV3Type.nextWhen,
                            color = if (fact.due) palette.textError else palette.textPrimary,
                        )
                        Text(
                            text = fact.label,
                            style = FitV3Type.rowSub,
                            color = palette.textTertiary,
                            modifier = Modifier.padding(top = 2.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FitMoneyHero(
    amount: String,
    modifier: Modifier = Modifier,
    currency: String? = null,
    label: String? = null,
    sub: String? = null,
    /**
     * Non-null turns the amount into the field the coach types into — Withdraw. The metrics are
     * the same either way, so the number does not jump when the screen stops reading and starts
     * asking.
     */
    onAmountChange: ((String) -> Unit)? = null,
    amountPlaceholder: String? = null,
) {
    val palette = LocalFitV3Palette.current
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (label != null) {
            Text(
                text = label,
                style = FitV3Type.rowSub,
                color = palette.textTertiary,
                textAlign = TextAlign.Center,
            )
        }
        // Baselines, not centres: the currency sits a third the height of the amount, and
        // centring it floats the symbol in the middle of the digits.
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.padding(top = 6.dp),
        ) {
            if (currency != null) {
                Text(
                    text = currency,
                    style = FitV3Type.moneyHeroCurrency,
                    color = palette.textSecondary,
                    modifier = Modifier.alignByBaseline(),
                )
            }
            if (onAmountChange == null) {
                Text(
                    text = amount,
                    style = FitV3Type.moneyHero,
                    color = palette.textPrimary,
                    modifier = Modifier.alignByBaseline(),
                )
            } else {
                BasicTextField(
                    state = rememberSyncedTextFieldState(amount, onAmountChange),
                    lineLimits = TextFieldLineLimits.SingleLine,
                    textStyle = FitV3Type.moneyHero.copy(color = palette.textPrimary),
                    cursorBrush = SolidColor(LocalFitV3Palette.current.accent),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier
                        .width(IntrinsicSize.Min)
                        .widthIn(min = 120.dp)
                        .alignByBaseline(),
                    decorator = { inner ->
                        if (amount.isEmpty() && amountPlaceholder != null) {
                            Text(
                                text = amountPlaceholder,
                                style = FitV3Type.moneyHero,
                                color = palette.textTertiary,
                            )
                        }
                        inner()
                    },
                )
            }
        }
        if (sub != null) {
            Text(
                text = sub,
                style = FitV3Type.rowSub,
                color = palette.textTertiary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 6.dp),
            )
        }
    }
}

/** One half of [FitMoneyCard]'s bottom row: `.cd-i-tl` label, `.cd-mc-v` amount, `.cd-mc-sub` line. */
data class FitMoneyCell(
    val label: String,
    val value: String,
    val sub: String? = null,
    /** Money the person owes — the athlete's Owed — reads in the error ink. */
    val due: Boolean = false,
    val onClick: (() -> Unit)? = null,
)

/**
 * `.cd-mc` (v2.5) — one full-width cell with the total, then two cells split by a hairline.
 * Coach Home: This week | Cash · Card. Athlete Home: Available | Owed · Booked. The chevron
 * shows only when the top cell is a door.
 *
 * The self-paced week reads the same card as a count: [amount] "5" [of] "of 8", a [progress]
 * bar under the line, and the split only where there is one — the athlete's week has none.
 */
@Composable
fun FitMoneyCard(
    label: String,
    amount: String,
    start: FitMoneyCell?,
    end: FitMoneyCell?,
    modifier: Modifier = Modifier,
    badge: (@Composable () -> Unit)? = null,
    sub: String? = null,
    of: String? = null,
    progress: Float? = null,
    progressTone: FitV3Tone = FitV3Tone.Income,
    chevron: (@Composable () -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    val palette = LocalFitV3Palette.current
    val shape = RoundedCornerShape(FitV3Geometry.panelRadius)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .fitV3Surface(shape)
            .clip(shape),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = label, style = FitV3Type.rowSub, color = palette.textTertiary)
                Row(
                    modifier = Modifier.padding(top = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(text = amount, style = FitV3Type.moneyCardTotal, color = palette.textPrimary)
                        if (of != null) {
                            Text(
                                text = of,
                                style = FitV3Type.moneyCardOf,
                                color = palette.textSecondary,
                                modifier = Modifier.padding(bottom = 3.dp),
                            )
                        }
                    }
                    badge?.invoke()
                }
                if (sub != null) {
                    Text(
                        text = sub,
                        style = FitV3Type.rowSub,
                        color = palette.textTertiary,
                        modifier = Modifier.padding(top = 3.dp),
                    )
                }
                if (progress != null) {
                    FitThinProgress(
                        fraction = progress,
                        tone = progressTone,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                }
            }
            if (chevron != null && onClick != null) {
                Box(modifier = Modifier.size(18.dp), contentAlignment = Alignment.Center) {
                    CompositionLocalProvider(LocalContentColor provides palette.textTertiary) { chevron() }
                }
            }
        }
        if (start == null || end == null) return@Column
        Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(palette.divider))
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            MoneyCell(start, Modifier.weight(1f))
            Box(modifier = Modifier.width(1.dp).fillMaxHeight().background(palette.divider))
            MoneyCell(end, Modifier.weight(1f))
        }
    }
}

@Composable
private fun MoneyCell(cell: FitMoneyCell, modifier: Modifier) {
    val palette = LocalFitV3Palette.current
    Column(
        modifier = modifier
            .fillMaxHeight()
            .then(if (cell.onClick != null) Modifier.clickable { cell.onClick.invoke() } else Modifier)
            .padding(horizontal = 16.dp, vertical = 14.dp),
    ) {
        Text(text = cell.label, style = FitV3Type.rowSub, color = palette.textTertiary)
        Text(
            text = cell.value,
            style = FitV3Type.moneyCardValue,
            color = if (cell.due) palette.textError else palette.textPrimary,
            modifier = Modifier.padding(top = 4.dp),
        )
        if (cell.sub != null) {
            Text(
                text = cell.sub,
                style = FitV3Type.rowSub,
                color = palette.textTertiary,
                modifier = Modifier.padding(top = 3.dp),
            )
        }
    }
}
