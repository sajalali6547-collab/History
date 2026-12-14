package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DarkArchivalColorScheme = darkColorScheme(
    primary = AntiqueBrass,
    onPrimary = OnBrassDark,
    primaryContainer = DeepBronze,
    onPrimaryContainer = WarmGoldHighlight,
    secondary = ClassifiedCrimson,
    onSecondary = ParchmentIvory,
    secondaryContainer = CrimsonContainer,
    onSecondaryContainer = CrimsonText,
    tertiary = WarmGoldHighlight,
    onTertiary = OnBrassDark,
    background = ObsidianCanvas,
    onBackground = ParchmentIvory,
    surface = ArchivalSlate,
    onSurface = ParchmentIvory,
    surfaceVariant = ElevatedDossier,
    onSurfaceVariant = AgedPewter,
    surfaceContainerLowest = ObsidianCanvas,
    surfaceContainerLow = ArchivalSlate,
    surfaceContainer = ElevatedDossier,
    surfaceContainerHigh = DossierHighlight,
    outline = BrassOutline,
    outlineVariant = SubtleDivider,
    error = ClassifiedCrimson,
    onError = ParchmentIvory
)

private val ArchivalShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun NetajiArchivalTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkArchivalColorScheme,
        typography = ArchivalTypography,
        shapes = ArchivalShapes,
        content = content
    )
}
