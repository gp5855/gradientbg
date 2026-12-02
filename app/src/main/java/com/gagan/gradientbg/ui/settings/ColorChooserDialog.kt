package com.gagan.gradientbg.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.gagan.gradientbg.data.GradientOptions

/** Simple HSV colour chooser; the picked colour is turned into a gradient. */
@Composable
fun ColorChooserDialog(
    initial: Color,
    onDismiss: () -> Unit,
    onConfirm: (Color) -> Unit,
) {
    val initialHsv = remember(initial) {
        FloatArray(3).also { android.graphics.Color.colorToHSV(initial.toArgb(), it) }
    }
    var hue by remember { mutableFloatStateOf(initialHsv[0]) }
    var sat by remember { mutableFloatStateOf(initialHsv[1]) }
    var value by remember { mutableFloatStateOf(initialHsv[2]) }

    val picked = Color.hsv(hue, sat.coerceIn(0f, 1f), value.coerceIn(0f, 1f))
    val preview = GradientOptions.custom(picked)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Choose a color") },
        text = {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .background(preview.horizontal(), RoundedCornerShape(16.dp)),
                )
                Spacer(Modifier.height(16.dp))

                LabeledTrack(
                    label = "Hue",
                    brush = Brush.horizontalGradient(
                        (0..6).map { Color.hsv(it * 60f, 1f, 1f) },
                    ),
                    value = hue,
                    range = 0f..360f,
                    onChange = { hue = it },
                )
                LabeledTrack(
                    label = "Saturation",
                    brush = Brush.horizontalGradient(
                        listOf(Color.hsv(hue, 0f, value), Color.hsv(hue, 1f, value)),
                    ),
                    value = sat,
                    range = 0f..1f,
                    onChange = { sat = it },
                )
                LabeledTrack(
                    label = "Brightness",
                    brush = Brush.horizontalGradient(
                        listOf(Color.Black, Color.hsv(hue, sat, 1f)),
                    ),
                    value = value,
                    range = 0f..1f,
                    onChange = { value = it },
                )
            }
        },
        confirmButton = { TextButton(onClick = { onConfirm(picked) }) { Text("Apply") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    )
}

@Composable
private fun LabeledTrack(
    label: String,
    brush: Brush,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    onChange: (Float) -> Unit,
) {
    Text(label, style = MaterialTheme.typography.labelMedium)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .padding(horizontal = 10.dp)
                .background(brush, RoundedCornerShape(6.dp)),
        )
        Slider(
            value = value,
            onValueChange = onChange,
            valueRange = range,
            colors = SliderDefaults.colors(
                activeTrackColor = Color.Transparent,
                inactiveTrackColor = Color.Transparent,
                activeTickColor = Color.Transparent,
                inactiveTickColor = Color.Transparent,
            ),
        )
    }
}
