package com.gagan.gradientbg.data

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

/** A two-stop gradient the user can pick for the templates. */
data class GradientOption(
    val id: String,
    val name: String,
    val start: Color,
    val end: Color,
) {
    val colors: List<Color> get() = listOf(start, end)

    fun vertical(): Brush = Brush.verticalGradient(colors)
    fun horizontal(): Brush = Brush.horizontalGradient(colors)
    fun diagonal(): Brush = Brush.linearGradient(colors)
}

object GradientOptions {
    const val CUSTOM_ID = "custom"

    val presets: List<GradientOption> = listOf(
        GradientOption("green", "Green", Color(0xFF22D36B), Color(0xFF00A04A)),
        GradientOption("purple", "Purple", Color(0xFFC77DFF), Color(0xFF8A2BE2)),
        GradientOption("orange", "Orange", Color(0xFFFF8A1F), Color(0xFFF25C00)),
        GradientOption("blue", "Blue", Color(0xFF5B9BFF), Color(0xFF1F5FE0)),
        GradientOption("amber", "Amber", Color(0xFFFFB81F), Color(0xFFE08A00)),
        GradientOption("red", "Red", Color(0xFFFF5A6A), Color(0xFFE0112B)),
        GradientOption("teal", "Teal", Color(0xFF1FD3B8), Color(0xFF008C84)),
    )

    val default: GradientOption = presets.first()

    /** Builds a gradient from a single colour picked in the chooser. */
    fun custom(base: Color): GradientOption = GradientOption(
        id = CUSTOM_ID,
        name = "Custom",
        start = lerp(base, Color.White, 0.25f),
        end = lerp(base, Color.Black, 0.25f),
    )
}
