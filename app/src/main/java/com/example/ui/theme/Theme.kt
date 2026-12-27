package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class SemanticColors(
    val success: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val plateBackdrop: Color,
)

val LocalSemanticColors = staticCompositionLocalOf {
    SemanticColors(
        success = SuccessGreen,
        successContainer = SuccessContainer,
        onSuccessContainer = OnSuccessContainer,
        plateBackdrop = Color(0xFFF8F9F7)
    )
}

private val LightColorScheme = lightColorScheme(
    primary = SlateTealPrimary,
    onPrimary = OnSlateTealPrimary,
    primaryContainer = SlateTealContainer,
    onPrimaryContainer = OnSlateTealContainer,
    secondary = CrimsonSecondary,
    onSecondary = OnCrimsonSecondary,
    secondaryContainer = CrimsonContainer,
    onSecondaryContainer = OnCrimsonContainer,
    tertiary = AmberTertiary,
    onTertiary = OnAmberTertiary,
    tertiaryContainer = AmberContainer,
    onTertiaryContainer = OnAmberContainer,
    background = ArchivalBackground,
    onBackground = ArchivalOnBackground,
    surface = ArchivalSurface,
    onSurface = ArchivalOnSurface,
    surfaceVariant = ArchivalSurfaceVariant,
    onSurfaceVariant = ArchivalOnSurfaceVariant,
    outline = ArchivalOutline,
    outlineVariant = ArchivalOutlineVariant,
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF2F5F4),
    surfaceContainer = Color(0xFFECF1EF),
    surfaceContainerHigh = Color(0xFFE5ECE9),
    surfaceContainerHighest = Color(0xFFDDE6E3),
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkTealPrimary,
    onPrimary = DarkOnTealPrimary,
    primaryContainer = DarkTealContainer,
    onPrimaryContainer = DarkOnTealContainer,
    secondary = DarkCrimsonSecondary,
    onSecondary = DarkOnCrimsonSecondary,
    secondaryContainer = DarkCrimsonContainer,
    onSecondaryContainer = DarkOnCrimsonContainer,
    tertiary = DarkAmberTertiary,
    onTertiary = DarkOnAmberTertiary,
    tertiaryContainer = DarkAmberContainer,
    onTertiaryContainer = DarkOnAmberContainer,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    surfaceContainerLowest = Color(0xFF0A1012),
    surfaceContainerLow = Color(0xFF141E21),
    surfaceContainer = Color(0xFF182428),
    surfaceContainerHigh = Color(0xFF1F2D31),
    surfaceContainerHighest = Color(0xFF28383D),
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun BhmsAnatomyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val semanticColors = if (darkTheme) {
        SemanticColors(
            success = DarkSuccessGreen,
            successContainer = DarkSuccessContainer,
            onSuccessContainer = DarkOnSuccessContainer,
            plateBackdrop = Color(0xFFF8F9F7)
        )
    } else {
        SemanticColors(
            success = SuccessGreen,
            successContainer = SuccessContainer,
            onSuccessContainer = OnSuccessContainer,
            plateBackdrop = Color(0xFFF8F9F7)
        )
    }

    CompositionLocalProvider(LocalSemanticColors provides semanticColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = AppShapes,
            content = content
        )
    }
}
