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

private val NetflixColorScheme = darkColorScheme(
  primary = NetflixRed,
  secondary = NetflixLightBlack,
  tertiary = NetflixDarkRed,
  background = NetflixDarkBackground,
  surface = NetflixBlack,
  onPrimary = NetflixWhite,
  onSecondary = NetflixWhite,
  onTertiary = NetflixWhite,
  onBackground = NetflixWhite,
  onSurface = NetflixWhite,
  surfaceVariant = NetflixLightBlack,
  onSurfaceVariant = NetflixLightGrey
)

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = true, // Force dark mode for Netflix Cinema experience
  dynamicColor: Boolean = false, // Disable dynamic colors to keep signature Netflix Red/Black styling
  content: @Composable () -> Unit,
) {
  val colorScheme = NetflixColorScheme

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
