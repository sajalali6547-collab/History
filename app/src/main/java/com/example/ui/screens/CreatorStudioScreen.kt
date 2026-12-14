package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.Subtitles
import androidx.compose.material.icons.outlined.Tag
import androidx.compose.material.icons.outlined.Title
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.DocumentaryRepository
import com.example.model.AppLanguage
import com.example.model.ThumbnailPreset
import com.example.ui.components.copyToClipboard
import com.example.ui.components.shareTextViaIntent
import com.example.ui.theme.AntiqueBrass
import com.example.ui.theme.ArchivalSlate
import com.example.ui.theme.ClassifiedCrimson
import com.example.ui.theme.DeepBronze
import com.example.ui.theme.DevanagariSerifFont
import com.example.ui.theme.ElevatedDossier
import com.example.ui.theme.ObsidianCanvas
import com.example.ui.theme.OnBrassDark
import com.example.ui.theme.ParchmentIvory
import com.example.ui.theme.WarmGoldHighlight
import com.example.viewmodel.DocumentaryUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CreatorStudioScreen(
    uiState: DocumentaryUiState,
    onSelectThumbnailPreset: (String) -> Unit,
    onOpenTeleprompter: () -> Unit,
    onBuildFormattedScript: (Boolean) -> String,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lang = uiState.language
    val kit = uiState.youtubeKit
    var includeCuesOnExport by rememberSaveable { mutableStateOf(true) }

    val selectedPreset: ThumbnailPreset = kit.thumbnailPresets.firstOrNull {
        it.id == uiState.selectedThumbnailPresetId
    } ?: kit.thumbnailPresets.first()

    val copiedMsg = if (lang == AppLanguage.HINDI) "क्लिपबोर्ड पर कॉपी हो गया" else "Copied to clipboard"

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
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "studio_header") {
                Column {
                    Text(
                        text = if (lang == AppLanguage.HINDI) "यूट्यूब क्रिएटर स्टूडियो" else "YOUTUBE CREATOR STUDIO",
                        style = MaterialTheme.typography.labelMedium,
                        color = AntiqueBrass
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = if (lang == AppLanguage.HINDI) {
                            "6–8 मिनट डॉक्यूमेंट्री प्रोडक्शन किट"
                        } else {
                            "6–8 Min Documentary Production Kit"
                        },
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            // 1. Teleprompter & Script Export Card
            item(key = "script_teleprompter_card") {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = ArchivalSlate,
                    border = BorderStroke(1.dp, AntiqueBrass.copy(alpha = 0.45f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Outlined.Subtitles,
                                    contentDescription = null,
                                    tint = AntiqueBrass
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = if (lang == AppLanguage.HINDI) "टेलीप्रॉम्प्टर और पूर्ण स्क्रिप्ट" else "Teleprompter & Full Script",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Text(
                                text = "${uiState.totalDurationFormatted} • ${uiState.totalWordCount}w",
                                style = MaterialTheme.typography.labelMedium,
                                color = WarmGoldHighlight
                            )
                        }

                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = if (lang == AppLanguage.HINDI) {
                                "वॉइसओवर रिकॉर्डिंग के लिए ऑटो-स्क्रॉलिंग डार्क टेलीप्रॉम्प्टर खोलें या बी-रोल व साउंड निर्देशों सहित पूरी स्क्रिप्ट कॉपी करें।"
                            } else {
                                "Launch the auto-scrolling dark teleprompter for smooth voiceover recording, or copy/share the full script with B-roll and SFX cues."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(Modifier.height(12.dp))
                        Button(
                            onClick = onOpenTeleprompter,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("studio_launch_teleprompter_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AntiqueBrass,
                                contentColor = OnBrassDark
                            )
                        ) {
                            Icon(imageVector = Icons.Outlined.Movie, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = if (lang == AppLanguage.HINDI) "फुल-स्क्रीन टेलीप्रॉम्प्टर शुरू करें" else "Launch Full-Screen Teleprompter",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (lang == AppLanguage.HINDI) "निर्यात में B-Roll / SFX निर्देश शामिल करें" else "Include B-Roll & SFX cues on export",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Switch(
                                checked = includeCuesOnExport,
                                onCheckedChange = { includeCuesOnExport = it },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = OnBrassDark,
                                    checkedTrackColor = AntiqueBrass
                                ),
                                modifier = Modifier.testTag("studio_include_cues_switch")
                            )
                        }

                        Spacer(Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    copyToClipboard(
                                        context,
                                        "Netaji Documentary Script",
                                        onBuildFormattedScript(includeCuesOnExport)
                                    )
                                    onShowMessage(copiedMsg)
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("studio_copy_script_button"),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (lang == AppLanguage.HINDI) "स्क्रिप्ट कॉपी" else "Copy Script")
                            }

                            OutlinedButton(
                                onClick = {
                                    shareTextViaIntent(
                                        context,
                                        "Netaji 1945 Documentary Script",
                                        onBuildFormattedScript(includeCuesOnExport)
                                    )
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("studio_share_script_button"),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (lang == AppLanguage.HINDI) "शेयर करें" else "Share")
                            }
                        }
                    }
                }
            }

            // 2. Interactive YouTube Thumbnail Concept Studio
            item(key = "thumbnail_studio_card") {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = ArchivalSlate,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = if (lang == AppLanguage.HINDI) "थंबनेल कॉन्सेप्ट प्रीव्यू (16:9)" else "THUMBNAIL CONCEPT STUDIO (16:9)",
                            style = MaterialTheme.typography.labelMedium,
                            color = AntiqueBrass
                        )
                        Spacer(Modifier.height(10.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            kit.thumbnailPresets.forEach { preset ->
                                FilterChip(
                                    selected = preset.id == selectedPreset.id,
                                    onClick = { onSelectThumbnailPreset(preset.id) },
                                    label = { Text(preset.label.get(lang)) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = DeepBronze,
                                        selectedLabelColor = WarmGoldHighlight
                                    ),
                                    modifier = Modifier.testTag("thumbnail_preset_${preset.id}")
                                )
                            }
                        }

                        Spacer(Modifier.height(10.dp))

                        // 16:9 YouTube Thumbnail Live Canvas
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                                .clip(RoundedCornerShape(12.dp))
                        ) {
                            Image(
                                painter = painterResource(id = DocumentaryRepository.heroArtworkRes),
                                contentDescription = stringResource(R.string.cd_thumbnail_preview),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(
                                                Color.Black.copy(alpha = 0.85f),
                                                Color.Black.copy(alpha = 0.45f),
                                                Color.Transparent
                                            )
                                        )
                                    )
                            )

                            Column(
                                modifier = Modifier
                                    .align(Alignment.CenterStart)
                                    .fillMaxWidth(0.76f)
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = ClassifiedCrimson
                                ) {
                                    Text(
                                        text = selectedPreset.badgeText,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }

                                Text(
                                    text = selectedPreset.headlineTop,
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 1.5.sp,
                                        shadow = Shadow(Color.Black, Offset(2f, 4f), 8f)
                                    ),
                                    color = ParchmentIvory
                                )

                                Text(
                                    text = selectedPreset.headlineMain,
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        fontFamily = DevanagariSerifFont,
                                        fontWeight = FontWeight.ExtraBold,
                                        shadow = Shadow(Color.Black, Offset(2f, 5f), 10f)
                                    ),
                                    color = WarmGoldHighlight
                                )
                            }
                        }

                        Spacer(Modifier.height(10.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            kit.thumbnailDesignNotes.forEach { note ->
                                Text(
                                    text = "• ${note.get(lang)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // 3. Video Title Options
            item(key = "titles_card") {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = ArchivalSlate,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Title, contentDescription = null, tint = AntiqueBrass)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = if (lang == AppLanguage.HINDI) "यूट्यूब टाइटल विकल्प" else "YouTube Title Options",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        kit.titles.forEach { option ->
                            val titleText = option.text.get(lang)
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = ElevatedDossier,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            copyToClipboard(context, "YouTube Title", titleText)
                                            onShowMessage(copiedMsg)
                                        }
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = option.styleLabel.get(lang),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = AntiqueBrass
                                        )
                                        Spacer(Modifier.height(2.dp))
                                        Text(
                                            text = titleText,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            copyToClipboard(context, "YouTube Title", titleText)
                                            onShowMessage(copiedMsg)
                                        },
                                        modifier = Modifier.testTag("copy_title_${option.id}")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ContentCopy,
                                            contentDescription = stringResource(R.string.action_copy_clipboard),
                                            tint = WarmGoldHighlight,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 4. YouTube Description with Chapters
            item(key = "description_card") {
                val descText = kit.description.get(lang)
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = ArchivalSlate,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Outlined.Description, contentDescription = null, tint = AntiqueBrass)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = if (lang == AppLanguage.HINDI) "वीडियो विवरण और टाइमस्टैम्प" else "Description & Chapter Timestamps",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            IconButton(
                                onClick = {
                                    copyToClipboard(context, "YouTube Description", descText)
                                    onShowMessage(copiedMsg)
                                },
                                modifier = Modifier.testTag("copy_description_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ContentCopy,
                                    contentDescription = stringResource(R.string.action_copy_clipboard),
                                    tint = WarmGoldHighlight
                                )
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = ElevatedDossier
                        ) {
                            Text(
                                text = descText,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }

            // 5. SEO Tags
            item(key = "seo_tags_card") {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = ArchivalSlate,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Outlined.Tag, contentDescription = null, tint = AntiqueBrass)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = if (lang == AppLanguage.HINDI) "SEO टैग्स" else "SEO Tags",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            OutlinedButton(
                                onClick = {
                                    copyToClipboard(context, "SEO Tags", kit.seoTags.joinToString(", "))
                                    onShowMessage(copiedMsg)
                                },
                                modifier = Modifier.testTag("copy_all_tags_button"),
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, AntiqueBrass.copy(alpha = 0.5f))
                            ) {
                                Text(
                                    text = if (lang == AppLanguage.HINDI) "सभी कॉपी करें" else "Copy All",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = WarmGoldHighlight
                                )
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            kit.seoTags.forEach { tag ->
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = ElevatedDossier,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier.clickable {
                                        copyToClipboard(context, "SEO Tag", tag)
                                        onShowMessage(copiedMsg)
                                    }
                                ) {
                                    Text(
                                        text = tag,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 6. Pinned Comment
            item(key = "pinned_comment_card") {
                val comment = kit.pinnedComment.get(lang)
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = ArchivalSlate,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ChatBubbleOutline,
                            contentDescription = null,
                            tint = AntiqueBrass,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (lang == AppLanguage.HINDI) "पिन किया जाने वाला कमेंट" else "Pinned Engagement Comment",
                                style = MaterialTheme.typography.titleSmall,
                                color = WarmGoldHighlight
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = comment,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        IconButton(
                            onClick = {
                                copyToClipboard(context, "Pinned Comment", comment)
                                onShowMessage(copiedMsg)
                            },
                            modifier = Modifier.testTag("copy_pinned_comment_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.ContentCopy,
                                contentDescription = stringResource(R.string.action_copy_clipboard),
                                tint = WarmGoldHighlight
                            )
                        }
                    }
                }
            }
        }
    }
}
