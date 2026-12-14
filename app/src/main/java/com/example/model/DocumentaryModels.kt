package com.example.model

import androidx.annotation.DrawableRes

enum class AppLanguage(val code: String, val badgeLabel: String) {
    HINDI("hi", "हिन्दी"),
    ENGLISH("en", "EN")
}

data class LocalizedText(
    val hindi: String,
    val english: String
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.HINDI -> hindi
        AppLanguage.ENGLISH -> english
    }
}

data class DocumentaryParagraph(
    val id: String,
    val text: LocalizedText,
    val isPullQuote: Boolean = false,
    val bRollCue: LocalizedText,
    val audioCue: LocalizedText
)

data class DocumentaryChapter(
    val id: String,
    val index: Int,
    val chapterCode: LocalizedText,
    val timecodeRange: String,
    val startTimestamp: String,
    val estimatedDurationSec: Int,
    val title: LocalizedText,
    val subtitle: LocalizedText,
    @DrawableRes val artworkRes: Int,
    val keyFact: LocalizedText,
    val paragraphs: List<DocumentaryParagraph>
) {
    fun wordCount(language: AppLanguage): Int =
        paragraphs.sumOf { p ->
            p.text.get(language)
                .trim()
                .split(Regex("\\s+"))
                .count { it.isNotBlank() }
        }
}

data class TimelineMilestone(
    val id: String,
    val year: String,
    val dateLabel: LocalizedText,
    val title: LocalizedText,
    val location: LocalizedText,
    val summary: LocalizedText,
    val isTurningPoint: Boolean = false
)

enum class InquiryVerdict {
    CRASH_SUPPORTED,
    CRASH_QUESTIONED,
    OFFICIAL_STANCE,
    UNPROVEN_THEORY
}

data class InquiryDossier(
    val id: String,
    val dossierCode: String,
    val yearSpan: String,
    val title: LocalizedText,
    val subtitle: LocalizedText,
    val verdict: InquiryVerdict,
    val verdictLabel: LocalizedText,
    val summary: LocalizedText,
    val keyFindings: List<LocalizedText>,
    val isTheory: Boolean = false
)

data class YouTubeTitleOption(
    val id: String,
    val styleLabel: LocalizedText,
    val text: LocalizedText
)

data class ThumbnailPreset(
    val id: String,
    val label: LocalizedText,
    val headlineTop: String,
    val headlineMain: String,
    val badgeText: String,
    val isHindiStyle: Boolean
)

data class YouTubePublishingKit(
    val titles: List<YouTubeTitleOption>,
    val thumbnailPresets: List<ThumbnailPreset>,
    val thumbnailDesignNotes: List<LocalizedText>,
    val description: LocalizedText,
    val seoTags: List<String>,
    val pinnedComment: LocalizedText
)

data class NarrationState(
    val isReady: Boolean = false,
    val isPlaying: Boolean = false,
    val activeChapterIndex: Int = 0,
    val activeParagraphIndex: Int = 0,
    val speechRate: Float = 1.0f,
    val ttsWarning: LocalizedText? = null
)
