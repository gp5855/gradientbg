# Gradient BG

An Android app (Jetpack Compose + Material 3) that lets the user pick a gradient
in a **Settings** page and instantly see it applied across **three template pages**.

- Package / application ID: `com.gagan.gradientbg`
- Min SDK 24, target SDK 37
- No third-party dependencies beyond the default Compose / AndroidX stack

## Features

- **Settings page** with a "Gradients" card containing 7 preset gradients:
  green, purple, orange, blue, amber, red and teal.
- **Color chooser** - the rainbow "+" circle opens a hue / saturation / brightness
  picker with a live preview. The chosen color is turned into a light-to-dark gradient.
- **Three templates** that all use the selected gradient:
  1. Full-screen vertical gradient with a centred card
  2. Gradient header with rounded bottom and a list below
  3. Diagonal gradient dashboard with translucent tiles
- **Persistence** - the selected preset (or custom color) is saved in
  `SharedPreferences` and restored on next launch.
- Bottom navigation bar: Template 1, Template 2, Template 3, Settings.

## Screenshots

Captured on a Zebra TC15 (720 x 1600).

| Settings | Preset selected | Color chooser |
|:---:|:---:|:---:|
| <img src="docs/screenshots/01_settings_default.png" width="220"/> | <img src="docs/screenshots/02_settings_purple.png" width="220"/> | <img src="docs/screenshots/03_color_chooser.png" width="220"/> |

| Template 1 | Template 2 | Template 3 |
|:---:|:---:|:---:|
| <img src="docs/screenshots/04_template1.png" width="220"/> | <img src="docs/screenshots/05_template2.png" width="220"/> | <img src="docs/screenshots/06_template3.png" width="220"/> |

## Project structure

```
app/src/main/java/com/gagan/gradientbg/
├── MainActivity.kt                 # Scaffold + bottom navigation
├── data/
│   ├── GradientOption.kt           # Gradient model + 7 presets + custom builder
│   └── GradientRepository.kt       # Selected gradient state + SharedPreferences
└── ui/
    ├── settings/
    │   ├── SettingsScreen.kt       # Gradient swatches, preview, chooser entry
    │   └── ColorChooserDialog.kt   # HSV color picker dialog
    ├── templates/Templates.kt      # TemplateOne / TemplateTwo / TemplateThree
    └── theme/                      # Material theme
```

### Adding a gradient

Add an entry to `GradientOptions.presets` in `GradientOption.kt`:

```kotlin
GradientOption("pink", "Pink", Color(0xFFFF7EB3), Color(0xFFE0407A))
```

It appears in Settings automatically.

## Build and run

Requirements: Android Studio with JDK 25 (the bundled JBR works) and an Android device or emulator.

```powershell
# From the project root; JAVA_HOME can point to Android Studio's JBR
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"

# Debug build + install on the connected device
.\gradlew.bat :app:installDebug

# Build APKs only
.\gradlew.bat :app:assembleDebug :app:assembleRelease
```

Outputs are written to `app/build/outputs/apk/`:

- `debug/app-debug.apk`
- `release/app-release-unsigned.apk` (must be signed before it can be installed)

Launch manually:

```powershell
adb shell am start -n com.gagan.gradientbg/.MainActivity
```
