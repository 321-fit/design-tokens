package com.fit321.fitui.text

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull

/**
 * A [TextFieldState] for a field whose screen still holds the text as a plain `value` with an
 * `onValueChange`, so moving a field to the state-based text field changes nothing for its callers.
 *
 * Typing reports each new text up at once. A `value` the screen sets on its own (cleared, reset,
 * loaded) is written back into the field with the cursor at the end. A screen that turns an edit
 * down — a length cap, digits only — keeps its old `value`; if the value has not caught up within
 * [REJECT_AFTER_MS], the field goes back to it, as the value-based field did. A `value` that is
 * one of this field's own reports the screen has not caught up with yet — the keys running ahead of
 * it — is not written back, or it would wipe what was typed since.
 */
@Composable
internal fun rememberSyncedTextFieldState(value: String, onValueChange: (String) -> Unit): TextFieldState {
    val state = rememberTextFieldState(value)
    val reported = remember { ArrayDeque<String>() }
    val latestValue by rememberUpdatedState(value)
    val latestOnChange by rememberUpdatedState(onValueChange)
    LaunchedEffect(state) {
        snapshotFlow { state.text.toString() }.collect { typed ->
            if (typed == latestValue) return@collect
            reported.addLast(typed)
            if (reported.size > REPORTED_KEPT) reported.removeFirst()
            latestOnChange(typed)
            // Taken as soon as the screen's value reaches this composable, however busy the frame;
            // only a screen that still hasn't after a while has turned the edit down.
            val taken = withTimeoutOrNull(REJECT_AFTER_MS) { snapshotFlow { latestValue }.first { it == typed } }
            if (taken == null && state.text.toString() == typed && latestValue != typed) {
                reported.clear()
                state.setTextAndPlaceCursorAtEnd(latestValue)
            }
        }
    }
    LaunchedEffect(value) {
        if (state.text.toString() == value) {
            reported.clear()
            return@LaunchedEffect
        }
        // Reports the screen has not caught up with yet: one of them coming back is an echo.
        val echo = reported.indexOf(value)
        if (echo >= 0) {
            repeat(echo + 1) { reported.removeFirst() }
            return@LaunchedEffect
        }
        reported.clear()
        state.setTextAndPlaceCursorAtEnd(value)
    }
    return state
}

/** Enough recent reports to recognise an echo; a screen never lags further behind the keys. */
private const val REPORTED_KEPT = 16

/** Long enough for a screen under load to take an edit, short enough that a refused key does not linger. */
private const val REJECT_AFTER_MS = 500L
