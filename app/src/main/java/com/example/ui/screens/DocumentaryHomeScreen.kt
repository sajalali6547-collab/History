package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Subtitles
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.DocumentaryRepository
import com.example.model.AppLanguage
import com.example.model.DocumentaryChapter
import com.example.ui.components.ArchivalStampBadge
import com.example.ui.theme.AntiqueBrass
import com.example.ui.theme.ArchivalSlate
import com.example.ui.theme.DeepBronze
import com.example.ui.theme.ElevatedDossier
import com.example.ui.theme.ObsidianCanvas
import com.example.ui.theme.OnBrassDark
import com.example.ui.theme.VerdictSupportedGreen
import com.example.ui.theme.WarmGoldHighlight
import com.example.viewmodel.DocumentaryUiState

@Composable
fun DocumentaryHomeScreen(
    uiState: DocumentaryUiState,
    onOpenChapter: (Int) -> Unit,
    onPlayDocumentary: () -> Unit,
    onPlayChapter: (Int) -> Unit,
    onOpenTeleprompter: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianCanvas),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "hero_banner") {
                DocumentaryHeroCard(
                    uiState = uiState,
                    onPlayDocumentary = onPlayDocumentary,
                    onOpenTeleprompter = onOpenTeleprompter
                )
            }

            item(key = "progress_strip") {
                DocumentaryProgressCard(
                    uiState = uiState,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            item(key = "chapters_header") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = if (lang == AppLanguage.HINDI) "डॉक्यूमेंट्री अध्याय" else "DOCUMENTARY CHAPTERS",
                            style = MaterialTheme.typography.labelMedium,
                            color = AntiqueBrass
                        )
                        Text(
                            text = if (lang == AppLanguage.HINDI) {
                                "7 भाग • विस्तारित ऐतिहासिक कथा"
                            } else {
                                "7 Segments • Expanded Historical Narrative"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    ArchivalStampBadge(
                        text = uiState.totalDurationFormatted,
                        isCrimson = false
                    )
                }
            }

            items(
                items = uiState.chapters,
                key = { it.id }
            ) { chapter ->
                val isCompleted = chapter.id in uiState.completedChapterIds
                val isActivePlaying = uiState.narration.isPlaying &&
                    uiState.narration.activeChapterIndex == chapter.index
                ChapterListCard(
                    chapter = chapter,
                    language = lang,
                    isCompleted = isCompleted,
                    isActivePlaying = isActivePlaying,
                    onOpen = { onOpenChapter(chapter.index) },
                    onQuickPlay = { onPlayChapter(chapter.index) },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun DocumentaryHeroCard(
    uiState: DocumentaryUiState,
    onPlayDocumentary: () -> Unit,
    onOpenTeleprompter: () -> Unit
) {
    val lang = uiState.language
    val isPlaying = uiState.narration.isPlaying

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(ArchivalSlate)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10f)
            ) {
                Image(
                    painter = painterResource(id = DocumentaryRepository.heroArtworkRes),
                    contentDescription = stringResource(R.string.cd_hero_banner),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.25f),
                                    Color.Black.copy(alpha = 0.45f),
                                    ArchivalSlate
                                )
                            )
                        )
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ArchivalStampBadge(
                        text = if (lang == AppLanguage.HINDI) "18 अगस्त 1945 • गोपनीय अभिलेख" else "18 AUG 1945 • ARCHIVE",
                        isCrimson = true
                    )
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = ObsidianCanvas.copy(alpha = 0.78f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Schedule,
                                contentDescription = null,
                                tint = WarmGoldHighlight,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = "${uiState.totalDurationFormatted} • ${uiState.totalWordCount} ${if (lang == AppLanguage.HINDI) "शब्द" else "words"}",
                                style = MaterialTheme.typography.labelSmall,
                                color = WarmGoldHighlight
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = if (lang == AppLanguage.HINDI) {
                            "नेताजी: 1945 का रहस्य"
                        } else {
                            "Netaji: The 1945 Mystery"
                        },
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = if (lang == AppLanguage.HINDI) {
                            "सुभाष चंद्र बोस का क्रांतिकारी सफ़र, आज़ाद हिंद फ़ौज और ताइहोकू विमान हादसे की संपूर्ण 7–8 मिनट की डॉक्यूमेंट्री"
                        } else {
                            "An expanded 7–8 minute Hindi & English documentary on Subhas Chandra Bose, Azad Hind Fauj, and the unsolved 1945 mystery"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onPlayDocumentary,
                    modifier = Modifier
                        .weight(1.25f)
                        .height(48.dp)
                        .testTag("hero_play_documentary_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AntiqueBrass,
                        contentColor = OnBrassDark
                    )
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = when {
                            isPlaying && lang == AppLanguage.HINDI -> "नैरेशन रोकें"
                            isPlaying -> "Pause Audio"
                            lang == AppLanguage.HINDI -> "डॉक्यूमेंट्री सुनें"
                            else -> "Listen Now"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }

                OutlinedButton(
                    onClick = onOpenTeleprompter,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("hero_teleprompter_button"),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, AntiqueBrass.copy(alpha = 0.6f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = WarmGoldHighlight)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Subtitles,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (lang == AppLanguage.HINDI) "टेलीप्रॉम्प्टर" else "Teleprompter",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun DocumentaryProgressCard(
    uiState: DocumentaryUiState,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    val completedCount = uiState.completedChapterIds.size
    val totalCount = uiState.chapters.size

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = ArchivalSlate,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.AutoStories,
                        contentDescription = null,
                        tint = AntiqueBrass,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = if (lang == AppLanguage.HINDI) "डॉक्यूमेंट्री प्रगति" else "Documentary Progress",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Text(
                    text = "$completedCount / $totalCount",
                    style = MaterialTheme.typography.labelLarge,
                    color = WarmGoldHighlight
                )
            }
            Spacer(Modifier.height(10.dp))
            LinearProgressIndicator(
                progress = { uiState.completionFraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = AntiqueBrass,
                trackColor = ElevatedDossier
            )
        }
    }
}

@Composable
private fun ChapterListCard(
    chapter: DocumentaryChapter,
    language: AppLanguage,
    isCompleted: Boolean,
    isActivePlaying: Boolean,
    onOpen: () -> Unit,
    onQuickPlay: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onOpen() }
            .testTag("chapter_card_${chapter.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isActivePlaying) DeepBronze.copy(alpha = 0.55f) else ArchivalSlate
        ),
        border = BorderStroke(
            width = if (isActivePlaying) 1.5.dp else 1.dp,
            color = if (isActivePlaying) AntiqueBrass else MaterialTheme.colorScheme.outline
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(width = 92.dp, height = 84.dp)
                    .clip(RoundedCornerShape(12.dp))
            ) {
                Image(
                    painter = painterResource(id = chapter.artworkRes),
                    contentDescription = stringResource(R.string.cd_chapter_artwork),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color.Black.copy(alpha = 0.72f))
                            )
                        )
                )
                Text(
                    text = chapter.startTimestamp,
                    style = MaterialTheme.typography.labelSmall,
                    color = WarmGoldHighlight,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(6.dp)
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = chapter.chapterCode.get(language),
                        style = MaterialTheme.typography.labelMedium,
                        color = AntiqueBrass
                    )
                    Text(
                        text = "• ${chapter.timecodeRange}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Completed",
                            tint = VerdictSupportedGreen,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
                Spacer(Modifier.height(3.dp))
                Text(
                    text = chapter.title.get(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    text = chapter.subtitle.get(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(Modifier.width(8.dp))

            Surface(
                shape = CircleShape,
                color = if (isActivePlaying) AntiqueBrass else ElevatedDossier,
                border = BorderStroke(1.dp, AntiqueBrass.copy(alpha = 0.45f)),
                modifier = Modifier
                    .size(44.dp)
                    .clickable { onQuickPlay() }
                    .testTag("chapter_play_${chapter.id}")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (isActivePlaying) Icons.Default.GraphicEq else Icons.Default.PlayArrow,
                        contentDescription = stringResource(R.string.action_play_narration),
                        tint = if (isActivePlaying) OnBrassDark else WarmGoldHighlight,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}
