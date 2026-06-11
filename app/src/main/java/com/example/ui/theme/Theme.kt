package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val SeroColorScheme = darkColorScheme(
  primary = SeroAccent,
  onPrimary = SeroBackground,
  secondary = SeroGoldLight,
  onSecondary = SeroBackground,
  background = SeroBackground,
  onBackground = SeroNeutral,
  surface = SeroSurface,
  onSurface = SeroNeutral,
  tertiary = SeroMuted,
  onTertiary = SeroNeutral,
  outline = SeroAccent
)

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = true, // Force dark theme by default for premium feel
  dynamicColor: Boolean = false, // Disable dynamic colors to protect the strict gold/black design
  content: @Composable () -> Unit,
) {
  val colorScheme = SeroColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}
