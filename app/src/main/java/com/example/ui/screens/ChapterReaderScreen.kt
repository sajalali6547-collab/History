package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AppLanguage
import com.example.model.DocumentaryParagraph
import com.example.ui.components.ArchivalStampBadge
import com.example.ui.components.LanguageTogglePill
import com.example.ui.theme.AntiqueBrass
import com.example.ui.theme.ArchivalSlate
import com.example.ui.theme.DeepBronze
import com.example.ui.theme.DevanagariSerifFont
import com.example.ui.theme.ElevatedDossier
import com.example.ui.theme.ObsidianCanvas
import com.example.ui.theme.OnBrassDark
import com.example.ui.theme.VerdictSupportedGreen
import com.example.ui.theme.WarmGoldHighlight
import com.example.viewmodel.DocumentaryUiState

@Composable
fun ChapterReaderScreen(
    chapterIndex: Int,
    uiState: DocumentaryUiState,
    onBack: () -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    onToggleDirectorCues: () -> Unit,
    onToggleChapterCompleted: (String) -> Unit,
    onPlayParagraph: (Int, Int) -> Unit,
    onNavigateChapter: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    val safeIndex = chapterIndex.coerceIn(0, uiState.chapters.lastIndex)
    val chapter = uiState.chapters[safeIndex]
    val isCompleted = chapter.id in uiState.completedChapterIds
    val listState = rememberLazyListState()

    val isThisChapterNarrating = uiState.narration.activeChapterIndex == safeIndex

    LaunchedEffect(
        uiState.narration.activeChapterIndex,
        uiState.narration.activeParagraphIndex,
        uiState.narration.isPlaying
    ) {
        if (uiState.narration.isPlaying && uiState.narration.activeChapterIndex == safeIndex) {
            // Item index 0 is header banner, 1 is key fact card, paragraphs start at index 2
            listState.animateScrollToItem((uiState.narration.activeParagraphIndex + 2).coerceAtLeast(0))
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianCanvas),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Reader Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 760.dp)
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("reader_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.action_back),
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = chapter.chapterCode.get(lang),
                    style = MaterialTheme.typography.labelMedium,
                    color = AntiqueBrass
                )
                Text(
                    text = chapter.timecodeRange,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            LanguageTogglePill(
                language = lang,
                onSelectLanguage = onSelectLanguage
            )
            Spacer(Modifier.width(4.dp))
            IconButton(
                onClick = { onToggleChapterCompleted(chapter.id) },
                modifier = Modifier
                    .size(48.dp)
                    .testTag("reader_complete_toggle")
            ) {
                Icon(
                    imageVector = if (isCompleted) Icons.Default.CheckCircle else Icons.Outlined.CheckCircle,
                    contentDescription = "Mark chapter completed",
                    tint = if (isCompleted) VerdictSupportedGreen else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "chapter_header_${chapter.id}") {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                            .clip(RoundedCornerShape(18.dp))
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
                                        listOf(
                                            Color.Transparent,
                                            Color.Black.copy(alpha = 0.78f)
                                        )
                                    )
                                )
                        )
                        Row(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ArchivalStampBadge(text = chapter.chapterCode.get(lang), isCrimson = true)
                            ArchivalStampBadge(text = chapter.timecodeRange, isCrimson = false)
                        }
                        Text(
                            text = chapter.title.get(lang),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(14.dp)
                        )
                    }

                    Spacer(Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (lang == AppLanguage.HINDI) {
                                "किसी भी अनुच्छेद पर टैप कर वहीं से सुनें"
                            } else {
                                "Tap any paragraph to narrate from there"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                        FilterChip(
                            selected = uiState.showDirectorCues,
                            onClick = onToggleDirectorCues,
                            label = {
                                Text(
                                    text = if (lang == AppLanguage.HINDI) "दृश्य निर्देश" else "B-Roll Cues",
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Movie,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = DeepBronze,
                                selectedLabelColor = WarmGoldHighlight,
                                selectedLeadingIconColor = WarmGoldHighlight
                            ),
                            modifier = Modifier.testTag("reader_director_cues_chip")
                        )
                    }
                }
            }

            item(key = "key_fact_${chapter.id}") {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = DeepBronze.copy(alpha = 0.42f),
                    border = BorderStroke(1.dp, AntiqueBrass.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Lightbulb,
                            contentDescription = null,
                            tint = WarmGoldHighlight,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (lang == AppLanguage.HINDI) "ऐतिहासिक तथ्य" else "ARCHIVAL NOTE",
                                style = MaterialTheme.typography.labelSmall,
                                color = AntiqueBrass,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(3.dp))
                            Text(
                                text = chapter.keyFact.get(lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            itemsIndexed(
                items = chapter.paragraphs,
                key = { _, p -> p.id }
            ) { paragraphIdx, paragraph ->
                val isSpeakingNow = isThisChapterNarrating &&
                    uiState.narration.activeParagraphIndex == paragraphIdx
                ParagraphReaderCard(
                    paragraph = paragraph,
                    language = lang,
                    isActive = isSpeakingNow,
                    isPlaying = isSpeakingNow && uiState.narration.isPlaying,
                    showDirectorCues = uiState.showDirectorCues,
                    onTapSpeak = { onPlayParagraph(safeIndex, paragraphIdx) }
                )
            }

            item(key = "chapter_nav_footer") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp, bottom = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (safeIndex > 0) {
                        OutlinedButton(
                            onClick = { onNavigateChapter(safeIndex - 1) },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("reader_prev_chapter_button"),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = if (lang == AppLanguage.HINDI) "पिछला अध्याय" else "Previous",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }

                    if (safeIndex < uiState.chapters.lastIndex) {
                        Button(
                            onClick = { onNavigateChapter(safeIndex + 1) },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("reader_next_chapter_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AntiqueBrass,
                                contentColor = OnBrassDark
                            )
                        ) {
                            Text(
                                text = if (lang == AppLanguage.HINDI) "अगला अध्याय" else "Next Chapter",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ParagraphReaderCard(
    paragraph: DocumentaryParagraph,
    language: AppLanguage,
    isActive: Boolean,
    isPlaying: Boolean,
    showDirectorCues: Boolean,
    onTapSpeak: () -> Unit
) {
    val bgColor by animateColorAsState(
        targetValue = when {
            isActive -> DeepBronze.copy(alpha = 0.52f)
            paragraph.isPullQuote -> ArchivalSlate
            else -> ArchivalSlate.copy(alpha = 0.72f)
        },
        label = "paragraphBg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isActive) AntiqueBrass else MaterialTheme.colorScheme.outlineVariant,
        label = "paragraphBorder"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onTapSpeak() }
            .testTag("paragraph_card_${paragraph.id}"),
        shape = RoundedCornerShape(14.dp),
        color = bgColor,
        border = BorderStroke(if (isActive) 1.5.dp else 1.dp, borderColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            if (paragraph.isPullQuote) {
                Row(verticalAlignment = Alignment.Top) {
                    Box(
                        modifier = Modifier
                            .width(4.dp)
                            .height(54.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(AntiqueBrass)
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = paragraph.text.get(language),
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontFamily = DevanagariSerifFont,
                            fontStyle = FontStyle.Italic
                        ),
                        color = WarmGoldHighlight,
                        modifier = Modifier.weight(1f)
                    )
                }
            } else {
                Text(
                    text = paragraph.text.get(language),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (isPlaying) {
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.VolumeUp,
                        contentDescription = null,
                        tint = AntiqueBrass,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (language == AppLanguage.HINDI) "अभी सुनाया जा रहा है…" else "Narrating now…",
                        style = MaterialTheme.typography.labelSmall,
                        color = AntiqueBrass
                    )
                }
            }

            AnimatedVisibility(visible = showDirectorCues) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(ElevatedDossier)
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Outlined.Videocam,
                            contentDescription = null,
                            tint = AntiqueBrass,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = paragraph.bRollCue.get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Outlined.MusicNote,
                            contentDescription = null,
                            tint = WarmGoldHighlight,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = paragraph.audioCue.get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
