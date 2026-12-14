package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.HistoryEdu
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.InquiryDossier
import com.example.model.InquiryVerdict
import com.example.model.TimelineMilestone
import com.example.ui.theme.AntiqueBrass
import com.example.ui.theme.ArchivalSlate
import com.example.ui.theme.ClassifiedCrimson
import com.example.ui.theme.DeepBronze
import com.example.ui.theme.ElevatedDossier
import com.example.ui.theme.ObsidianCanvas
import com.example.ui.theme.VerdictQuestionedAmber
import com.example.ui.theme.VerdictQuestionedBg
import com.example.ui.theme.VerdictSupportedBg
import com.example.ui.theme.VerdictSupportedGreen
import com.example.ui.theme.VerdictUnprovenBg
import com.example.ui.theme.VerdictUnprovenRose
import com.example.ui.theme.WarmGoldHighlight
import com.example.viewmodel.DocumentaryUiState

private enum class ArchiveFilterTab {
    TIMELINE,
    COMMISSIONS,
    THEORIES
}

@Composable
fun ArchiveScreen(
    uiState: DocumentaryUiState,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    var selectedTab by rememberSaveable { mutableStateOf(ArchiveFilterTab.COMMISSIONS) }
    var expandedDossierId by rememberSaveable { mutableStateOf<String?>("inq_mukherjee") }

    val commissions = uiState.dossiers.filter { !it.isTheory }
    val theories = uiState.dossiers.filter { it.isTheory }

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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "archive_header") {
                Column {
                    Text(
                        text = if (lang == AppLanguage.HINDI) "अभिलेखागार एवं जांच फ़ाइलें" else "INVESTIGATION DOSSIER",
                        style = MaterialTheme.typography.labelMedium,
                        color = AntiqueBrass
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = if (lang == AppLanguage.HINDI) {
                            "1897–2017: तथ्य, आयोग और सिद्धांत"
                        } else {
                            "1897–2017: Timeline, Commissions & Theories"
                        },
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ArchiveFilterChip(
                            selected = selectedTab == ArchiveFilterTab.COMMISSIONS,
                            label = if (lang == AppLanguage.HINDI) "जांच आयोग" else "Commissions",
                            icon = Icons.Outlined.Gavel,
                            onClick = { selectedTab = ArchiveFilterTab.COMMISSIONS },
                            tag = "archive_tab_commissions"
                        )
                        ArchiveFilterChip(
                            selected = selectedTab == ArchiveFilterTab.TIMELINE,
                            label = if (lang == AppLanguage.HINDI) "समयरेखा" else "Timeline",
                            icon = Icons.Outlined.HistoryEdu,
                            onClick = { selectedTab = ArchiveFilterTab.TIMELINE },
                            tag = "archive_tab_timeline"
                        )
                        ArchiveFilterChip(
                            selected = selectedTab == ArchiveFilterTab.THEORIES,
                            label = if (lang == AppLanguage.HINDI) "सिद्धांत" else "Theories",
                            icon = Icons.Outlined.Balance,
                            onClick = { selectedTab = ArchiveFilterTab.THEORIES },
                            tag = "archive_tab_theories"
                        )
                    }
                }
            }

            when (selectedTab) {
                ArchiveFilterTab.TIMELINE -> {
                    items(uiState.timeline, key = { it.id }) { milestone ->
                        TimelineMilestoneCard(milestone = milestone, language = lang)
                    }
                }

                ArchiveFilterTab.COMMISSIONS -> {
                    items(commissions, key = { it.id }) { dossier ->
                        InquiryDossierCard(
                            dossier = dossier,
                            language = lang,
                            expanded = expandedDossierId == dossier.id,
                            onToggle = {
                                expandedDossierId = if (expandedDossierId == dossier.id) null else dossier.id
                            }
                        )
                    }
                }

                ArchiveFilterTab.THEORIES -> {
                    items(theories, key = { it.id }) { dossier ->
                        InquiryDossierCard(
                            dossier = dossier,
                            language = lang,
                            expanded = expandedDossierId == dossier.id,
                            onToggle = {
                                expandedDossierId = if (expandedDossierId == dossier.id) null else dossier.id
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ArchiveFilterChip(
    selected: Boolean,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    tag: String
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label, style = MaterialTheme.typography.labelLarge) },
        leadingIcon = {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(16.dp))
        },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = DeepBronze,
            selectedLabelColor = WarmGoldHighlight,
            selectedLeadingIconColor = WarmGoldHighlight,
            containerColor = ArchivalSlate
        ),
        modifier = Modifier.testTag(tag)
    )
}

@Composable
private fun TimelineMilestoneCard(
    milestone: TimelineMilestone,
    language: AppLanguage
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(62.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (milestone.isTurningPoint) ClassifiedCrimson else DeepBronze,
                border = BorderStroke(
                    1.dp,
                    if (milestone.isTurningPoint) ClassifiedCrimson else AntiqueBrass.copy(alpha = 0.6f)
                )
            ) {
                Text(
                    text = milestone.year,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                )
            }
            Spacer(Modifier.height(6.dp))
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .height(82.dp)
                    .background(
                        if (milestone.isTurningPoint) ClassifiedCrimson.copy(alpha = 0.55f)
                        else AntiqueBrass.copy(alpha = 0.35f)
                    )
            )
        }

        Spacer(Modifier.width(10.dp))

        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(14.dp),
            color = ArchivalSlate,
            border = BorderStroke(
                1.dp,
                if (milestone.isTurningPoint) ClassifiedCrimson.copy(alpha = 0.55f)
                else MaterialTheme.colorScheme.outline
            )
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = milestone.dateLabel.get(language),
                    style = MaterialTheme.typography.labelSmall,
                    color = if (milestone.isTurningPoint) ClassifiedCrimson else AntiqueBrass
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = milestone.title.get(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.Place,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = milestone.location.get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    text = milestone.summary.get(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f)
                )
            }
        }
    }
}

@Composable
private fun InquiryDossierCard(
    dossier: InquiryDossier,
    language: AppLanguage,
    expanded: Boolean,
    onToggle: () -> Unit
) {
    val (badgeFg, badgeBg) = when (dossier.verdict) {
        InquiryVerdict.CRASH_SUPPORTED -> VerdictSupportedGreen to VerdictSupportedBg
        InquiryVerdict.CRASH_QUESTIONED -> VerdictQuestionedAmber to VerdictQuestionedBg
        InquiryVerdict.OFFICIAL_STANCE -> WarmGoldHighlight to DeepBronze
        InquiryVerdict.UNPROVEN_THEORY -> VerdictUnprovenRose to VerdictUnprovenBg
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle() }
            .testTag("dossier_card_${dossier.id}"),
        shape = RoundedCornerShape(16.dp),
        color = ArchivalSlate,
        border = BorderStroke(
            width = if (expanded) 1.5.dp else 1.dp,
            color = if (expanded) AntiqueBrass else MaterialTheme.colorScheme.outline
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${dossier.dossierCode} • ${dossier.yearSpan}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = badgeBg,
                    border = BorderStroke(1.dp, badgeFg.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = dossier.verdictLabel.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = badgeFg,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = dossier.title.get(language),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = dossier.subtitle.get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = AntiqueBrass
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Collapse dossier" else "Expand dossier",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(Modifier.height(8.dp))
            Text(
                text = dossier.summary.get(language),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(ElevatedDossier)
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (language == AppLanguage.HINDI) "प्रमुख बिंदु एवं साक्ष्य" else "KEY FINDINGS & EVIDENCE",
                        style = MaterialTheme.typography.labelSmall,
                        color = AntiqueBrass,
                        fontWeight = FontWeight.Bold
                    )
                    dossier.keyFindings.forEach { finding ->
                        Row(verticalAlignment = Alignment.Top) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 7.dp)
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(badgeFg)
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = finding.get(language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}
