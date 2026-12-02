package com.gagan.gradientbg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.gagan.gradientbg.data.GradientRepository
import com.gagan.gradientbg.ui.settings.SettingsScreen
import com.gagan.gradientbg.ui.templates.TemplateOne
import com.gagan.gradientbg.ui.templates.TemplateThree
import com.gagan.gradientbg.ui.templates.TemplateTwo
import com.gagan.gradientbg.ui.theme.GradientbgTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GradientbgTheme {
                AppRoot()
            }
        }
    }
}

private enum class Page(val label: String) {
    Template1("Template 1"),
    Template2("Template 2"),
    Template3("Template 3"),
    Settings("Settings"),
}

@Composable
private fun AppRoot() {
    val context = LocalContext.current
    val repository = remember { GradientRepository(context) }
    var page by rememberSaveable { mutableStateOf(Page.Settings) }
    val gradient = repository.selected

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                Page.entries.forEach { p ->
                    NavigationBarItem(
                        selected = page == p,
                        onClick = { page = p },
                        icon = { Text(if (p == Page.Settings) "⚙" else "${p.ordinal + 1}") },
                        label = { Text(p.label) },
                    )
                }
            }
        },
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)
        when (page) {
            Page.Template1 -> TemplateOne(gradient, contentModifier)
            Page.Template2 -> TemplateTwo(gradient, contentModifier)
            Page.Template3 -> TemplateThree(gradient, contentModifier)
            Page.Settings -> SettingsScreen(repository, contentModifier)
        }
    }
}
