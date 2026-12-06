package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val CasinoDarkColorScheme =
  darkColorScheme(
    primary = GoldPrimary,
    onPrimary = Color.Black,
    primaryContainer = GoldDark,
    onPrimaryContainer = GoldLight,
    secondary = CasinoGreenLight,
    onSecondary = Color.White,
    tertiary = GoldLight,
    background = DarkBackground,
    onBackground = OnDarkSurface,
    surface = DarkSurface,
    onSurface = OnDarkSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = OnDarkSurfaceVariant,
    error = Color(0xFFCF6679),
    onError = Color.Black,
  )

private val CasinoLightColorScheme =
  lightColorScheme(
    primary = CasinoGreen,
    onPrimary = Color.White,
    primaryContainer = CasinoGreenLight,
    onPrimaryContainer = Color.White,
    secondary = GoldDark,
    onSecondary = Color.Black,
    tertiary = GoldPrimary,
    background = Color(0xFFF1F8F2),
    onBackground = Color(0xFF111C13),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF111C13),
    surfaceVariant = Color(0xFFE0E8E1),
    onSurfaceVariant = Color(0xFF425244),
    error = Color(0xFFB00020),
    onError = Color.White,
  )

@Composable
fun ThaiDummyTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false, // Default to true casino theme over dynamic color
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }
      darkTheme -> CasinoDarkColorScheme
      else -> CasinoLightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
