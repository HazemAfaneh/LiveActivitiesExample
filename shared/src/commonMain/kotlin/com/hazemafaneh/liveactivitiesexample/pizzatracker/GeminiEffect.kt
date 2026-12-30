package com.hazemafaneh.liveactivitiesexample.pizzatracker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState

/**
 * Whether to show the live card and chip on Samsung, which always adds Gemini's glow and branding.
 * Remembered between launches. `null` on phones where the setting does nothing.
 */
@Composable
expect fun rememberGeminiEffect(): MutableState<Boolean>?
