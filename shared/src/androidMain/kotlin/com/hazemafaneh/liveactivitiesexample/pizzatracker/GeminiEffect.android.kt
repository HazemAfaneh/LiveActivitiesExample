package com.hazemafaneh.liveactivitiesexample.pizzatracker

import android.content.Context
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

@Composable
actual fun rememberGeminiEffect(): MutableState<Boolean>? {
    if (!Build.MANUFACTURER.equals("samsung", ignoreCase = true)) return null
    val context = LocalContext.current.applicationContext
    return remember(context) { SavedBoolean(context, "gemini_effect") }
}

/** A Compose state that is also written to preferences. */
private class SavedBoolean(
    context: Context,
    private val key: String,
) : MutableState<Boolean> {
    private val preferences = context.getSharedPreferences("example", Context.MODE_PRIVATE)
    private val state = mutableStateOf(preferences.getBoolean(key, false))

    override var value: Boolean
        get() = state.value
        set(value) {
            state.value = value
            preferences.edit().putBoolean(key, value).apply()
        }

    override fun component1(): Boolean = value
    override fun component2(): (Boolean) -> Unit = { value = it }
}
