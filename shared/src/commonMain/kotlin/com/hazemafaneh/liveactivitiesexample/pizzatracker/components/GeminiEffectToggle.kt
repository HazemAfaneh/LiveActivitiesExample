package com.hazemafaneh.liveactivitiesexample.pizzatracker.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.hazemafaneh.liveactivitiesexample.pizzatracker.PizzaTheme
import com.hazemafaneh.liveactivitiesexample.pizzatracker.bodyFont
import com.hazemafaneh.liveactivitiesexample.pizzatracker.panelShape

@Composable
fun GeminiEffectToggle(
    enabled: Boolean,
    onChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = panelShape,
        color = PizzaTheme.surface,
        border = BorderStroke(1.dp, PizzaTheme.line),
    ) {
        Row(
            modifier = Modifier
                .toggleable(value = enabled, role = Role.Switch, onValueChange = onChange)
                .padding(horizontal = 18.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(1.dp),
            ) {
                Text(
                    text = "Gemini effect",
                    fontSize = 14.sp,
                    fontFamily = bodyFont,
                    fontWeight = FontWeight.SemiBold,
                    color = PizzaTheme.ink,
                    letterSpacing = (-0.01).em,
                )
                Text(
                    text = if (enabled) {
                        "Live card and chip, Gemini glow"
                    } else {
                        "Normal notification, no glow"
                    },
                    fontSize = 11.5.sp,
                    fontFamily = bodyFont,
                    color = PizzaTheme.sub,
                )
            }
            Switch(
                checked = enabled,
                onCheckedChange = null,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = PizzaTheme.accent,
                    checkedThumbColor = PizzaTheme.accentInk,
                ),
            )
        }
    }
}
