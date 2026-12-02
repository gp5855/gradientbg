package com.gagan.gradientbg.data

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb

/**
 * Holds the currently selected gradient as Compose state and persists it
 * in SharedPreferences so it survives process death.
 */
class GradientRepository(context: Context) {
    private val prefs = context.applicationContext
        .getSharedPreferences("gradient_prefs", Context.MODE_PRIVATE)

    private var selectedId by mutableStateOf(prefs.getString(KEY_ID, GradientOptions.default.id)!!)
    var customColor by mutableIntStateOf(prefs.getInt(KEY_CUSTOM, DEFAULT_CUSTOM))
        private set

    val selected: GradientOption
        get() = if (selectedId == GradientOptions.CUSTOM_ID) {
            GradientOptions.custom(Color(customColor))
        } else {
            GradientOptions.presets.firstOrNull { it.id == selectedId } ?: GradientOptions.default
        }

    val isCustomSelected: Boolean get() = selectedId == GradientOptions.CUSTOM_ID

    fun selectPreset(option: GradientOption) {
        selectedId = option.id
        prefs.edit().putString(KEY_ID, option.id).apply()
    }

    fun selectCustom(color: Color) {
        customColor = color.toArgb()
        selectedId = GradientOptions.CUSTOM_ID
        prefs.edit()
            .putString(KEY_ID, GradientOptions.CUSTOM_ID)
            .putInt(KEY_CUSTOM, customColor)
            .apply()
    }

    private companion object {
        const val KEY_ID = "selected_id"
        const val KEY_CUSTOM = "custom_color"
        val DEFAULT_CUSTOM = Color(0xFFE91E63).toArgb()
    }
}
