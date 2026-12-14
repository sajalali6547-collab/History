package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.AppLanguage
import com.example.ui.components.LanguageTogglePill
import com.example.ui.theme.AntiqueBrass
import com.example.ui.theme.ArchivalSlate
import com.example.ui.theme.ClassifiedCrimson
import com.example.ui.theme.DeepBronze
import com.example.ui.theme.DevanagariSansFont
import com.example.ui.theme.DevanagariSerifFont
import com.example.ui.theme.ElevatedDossier
import com.example.ui.theme.ObsidianCanvas
import com.example.ui.theme.OnBrassDark
import com.example.ui.theme.ParchmentIvory
import com.example.ui.theme.WarmGoldHighlight
import com.example.viewmodel.DocumentaryUiState
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun TeleprompterScreen(
    uiState: DocumentaryUiState,
    onBack: () -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()

    var isScrolling by rememberSaveable { mutableStateOf(false) }
    var speedPxPerSec by rememberSaveable { mutableFloatStateOf(52f) }
    var fontSizeSp by rememberSaveable { mutableFloatStateOf(26f) }
    var showCues by rememberSaveable { mutableStateOf(true) }

    LaunchedEffect(isScrolling, speedPxPerSec) {
        if (!isScrolling) return@LaunchedEffect
        var lastNanos = 0L
        var residual = 0f
        while (isActive && isScrolling) {
            withFrameNanos { frameNanos ->
                if (lastNanos != 0L) {
                    val deltaSec = ((frameNanos - lastNanos) / 1_000_000_000f).coerceAtMost(0.1f)
                    residual += speedPxPerSec * deltaSec
                    val step = residual.toInt()
                    if (step > 0) {
                        residual -= step
                        val target = (scrollState.value + step).coerceAtMost(scrollState.maxValue)
                        if (target >= scrollState.maxValue && scrollState.maxValue > 0) {
                            isScrolling = false
                        }
                        scrollState.dispatchRawDelta(step.toFloat())
                    }
                }
                lastNanos = frameNanos
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianCanvas)
            .statusBarsPadding()
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top Director Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 820.dp)
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("teleprompter_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.action_back),
                    tint = ParchmentIvory
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (lang == AppLanguage.HINDI) "टेलीप्रॉम्प्टर मोड" else "TELEPROMPTER STUDIO",
                    style = MaterialTheme.typography.labelMedium,
                    color = AntiqueBrass
                )
                Text(
                    text = if (lang == AppLanguage.HINDI) {
                        "टैप कर रोकें/चलाएँ • ${uiState.totalDurationFormatted}"
                    } else {
                        "Tap script to play/pause • ${uiState.totalDurationFormatted}"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            LanguageTogglePill(
                language = lang,
                onSelectLanguage = onSelectLanguage
            )
        }

        // Teleprompter Script Viewport with subtle eye-line focal guide
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .widthIn(max = 820.dp)
                .clickable { isScrolling = !isScrolling }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(horizontal = 24.dp, vertical = 84.dp),
                verticalArrangement = Arrangement.spacedBy(22.dp)
            ) {
                uiState.chapters.forEach { chapter ->
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = DeepBronze,
                            border = BorderStroke(1.dp, AntiqueBrass.copy(alpha = 0.6f))
                        ) {
                            Text(
                                text = "[${chapter.timecodeRange}]  ${chapter.chapterCode.get(lang)} — ${chapter.title.get(lang)}",
                                style = MaterialTheme.typography.labelLarge,
                                color = WarmGoldHighlight,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }

                        chapter.paragraphs.forEach { paragraph ->
                            if (showCues) {
                                Text(
                                    text = "▸ ${paragraph.bRollCue.get(lang)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = AntiqueBrass.copy(alpha = 0.85f)
                                )
                            }

                            Text(
                                text = paragraph.text.get(lang),
                                fontFamily = if (paragraph.isPullQuote) DevanagariSerifFont else DevanagariSansFont,
                                fontWeight = if (paragraph.isPullQuote) FontWeight.Bold else FontWeight.Medium,
                                fontSize = fontSizeSp.sp,
                                lineHeight = (fontSizeSp * 1.55f).sp,
                                color = if (paragraph.isPullQuote) WarmGoldHighlight else ParchmentIvory
                            )
                        }
                    }
                }
                Spacer(Modifier.height(160.dp))
            }

            // Top & Bottom Cinematic Edge Fade
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .height(48.dp)
                    .background(
                        Brush.verticalGradient(listOf(ObsidianCanvas, Color.Transparent))
                    )
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(
                        Brush.verticalGradient(listOf(Color.Transparent, ObsidianCanvas))
                    )
            )

            // Eye-line reading focus marker
            Row(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 74.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 10.dp, height = 3.dp)
                        .background(ClassifiedCrimson)
                )
                Spacer(Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .size(width = 10.dp, height = 3.dp)
                        .background(ClassifiedCrimson)
                )
            }
        }

        // Bottom Teleprompter Controls Deck
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 820.dp),
            color = ArchivalSlate,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (lang == AppLanguage.HINDI) "गति" else "Speed",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.width(46.dp)
                    )
                    Slider(
                        value = speedPxPerSec,
                        onValueChange = { speedPxPerSec = it },
                        valueRange = 20f..140f,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("teleprompter_speed_slider"),
                        colors = SliderDefaults.colors(
                            thumbColor = AntiqueBrass,
                            activeTrackColor = AntiqueBrass,
                            inactiveTrackColor = ElevatedDossier
                        )
                    )
                    Text(
                        text = "${speedPxPerSec.roundToInt()}",
                        style = MaterialTheme.typography.labelMedium,
                        color = WarmGoldHighlight,
                        modifier = Modifier.width(34.dp)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = ElevatedDossier,
                            modifier = Modifier
                                .clickable { fontSizeSp = (fontSizeSp - 2f).coerceAtLeast(18f) }
                                .testTag("teleprompter_font_minus")
                        ) {
                            Text(
                                text = "A-",
                                style = MaterialTheme.typography.labelLarge,
                                color = ParchmentIvory,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = ElevatedDossier,
                            modifier = Modifier
                                .clickable { fontSizeSp = (fontSizeSp + 2f).coerceAtMost(40f) }
                                .testTag("teleprompter_font_plus")
                        ) {
                            Text(
                                text = "A+",
                                style = MaterialTheme.typography.labelLarge,
                                color = ParchmentIvory,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (showCues) DeepBronze else ElevatedDossier,
                            border = BorderStroke(
                                1.dp,
                                if (showCues) AntiqueBrass else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier
                                .clickable { showCues = !showCues }
                                .testTag("teleprompter_cues_toggle")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Movie,
                                    contentDescription = null,
                                    tint = if (showCues) WarmGoldHighlight else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = "Cues",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (showCues) WarmGoldHighlight else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                isScrolling = false
                                coroutineScope.launch { scrollState.animateScrollTo(0) }
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("teleprompter_reset_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.RestartAlt,
                                contentDescription = "Reset teleprompter to top",
                                tint = ParchmentIvory
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = AntiqueBrass,
                            modifier = Modifier
                                .size(52.dp)
                                .clickable { isScrolling = !isScrolling }
                                .testTag("teleprompter_play_pause_button")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (isScrolling) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = if (isScrolling) "Pause teleprompter" else "Start teleprompter",
                                    tint = OnBrassDark,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
