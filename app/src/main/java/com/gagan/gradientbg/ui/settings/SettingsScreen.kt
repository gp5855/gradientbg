package com.gagan.gradientbg.ui.settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gagan.gradientbg.data.GradientOption
import com.gagan.gradientbg.data.GradientOptions
import com.gagan.gradientbg.data.GradientRepository

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
    repository: GradientRepository,
    modifier: Modifier = Modifier,
) {
    var showChooser by remember { mutableStateOf(false) }
    var nameInput by rememberSaveable { mutableStateOf("") }
    var token by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )
        Spacer(Modifier.height(20.dp))

        Text(
            text = "Gradients",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = 4.dp, bottom = 8.dp),
        )

        OutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
        ) {
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                GradientOptions.presets.forEach { option ->
                    GradientSwatch(
                        brush = option.diagonal(),
                        shadowColor = option.end,
                        selected = !repository.isCustomSelected &&
                            repository.selected.id == option.id,
                        description = option.name,
                        onClick = { repository.selectPreset(option) },
                    )
                }
                // Chooser entry: rainbow ring that opens the colour picker.
                val custom = GradientOptions.custom(Color(repository.customColor))
                GradientSwatch(
                    brush = if (repository.isCustomSelected) {
                        custom.diagonal()
                    } else {
                        Brush.sweepGradient(
                            listOf(
                                Color.Red, Color.Yellow, Color.Green,
                                Color.Cyan, Color.Blue, Color.Magenta, Color.Red,
                            ),
                        )
                    },
                    shadowColor = if (repository.isCustomSelected) custom.end else Color.Gray,
                    selected = repository.isCustomSelected,
                    description = "Custom color chooser",
                    onClick = { showChooser = true },
                ) {
                    if (!repository.isCustomSelected) {
                        Text("+", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        SelectedPreview(repository.selected)

        Spacer(Modifier.height(24.dp))
        Text(
            text = "Token",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = 4.dp, bottom = 8.dp),
        )
        OutlinedTextField(
            value = nameInput,
            onValueChange = { nameInput = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Name") },
            singleLine = true,
        )
        Spacer(Modifier.height(12.dp))
        Button(
            onClick = { token = nameInput.trim() },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Show token")
        }
        if (token.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Token: $token",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
        }
    }

    if (showChooser) {
        ColorChooserDialog(
            initial = Color(repository.customColor),
            onDismiss = { showChooser = false },
            onConfirm = {
                repository.selectCustom(it)
                showChooser = false
            },
        )
    }
}

@Composable
private fun SelectedPreview(option: GradientOption) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp)
            .background(option.horizontal(), RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "Selected: ${option.name}",
            color = Color.White,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@Composable
private fun GradientSwatch(
    brush: Brush,
    shadowColor: Color,
    selected: Boolean,
    description: String,
    onClick: () -> Unit,
    content: @Composable () -> Unit = {},
) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .shadow(
                elevation = 10.dp,
                shape = CircleShape,
                ambientColor = shadowColor,
                spotColor = shadowColor,
            )
            .background(brush, CircleShape)
            .then(
                if (selected) {
                    Modifier.border(BorderStroke(3.dp, Color.White), CircleShape)
                } else {
                    Modifier
                },
            )
            .clickable(onClick = onClick)
            .semantics {
                contentDescription = description
                this.selected = selected
            },
        contentAlignment = Alignment.Center,
    ) {
        if (selected) {
            Text("✓", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        } else {
            content()
        }
    }
}
