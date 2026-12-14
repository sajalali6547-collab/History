package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.NarrationController
import com.example.data.DocumentaryRepository
import com.example.data.UserPreferencesStore
import com.example.model.AppLanguage
import com.example.model.DocumentaryChapter
import com.example.model.InquiryDossier
import com.example.model.LocalizedText
import com.example.model.NarrationState
import com.example.model.TimelineMilestone
import com.example.model.YouTubePublishingKit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DocumentaryUiState(
    val language: AppLanguage = AppLanguage.HINDI,
    val chapters: List<DocumentaryChapter> = DocumentaryRepository.chapters,
    val timeline: List<TimelineMilestone> = DocumentaryRepository.timelineMilestones,
    val dossiers: List<InquiryDossier> = DocumentaryRepository.inquiryDossiers,
    val youtubeKit: YouTubePublishingKit = DocumentaryRepository.youtubePublishingKit,
    val completedChapterIds: Set<String> = emptySet(),
    val showDirectorCues: Boolean = false,
    val selectedThumbnailPresetId: String = "thumb_hi",
    val narration: NarrationState = NarrationState()
) {
    val activeChapter: DocumentaryChapter
        get() = chapters.getOrElse(narration.activeChapterIndex) { chapters.first() }

    val totalWordCount: Int
        get() = chapters.sumOf { it.wordCount(language) }

    val totalDurationFormatted: String
        get() = DocumentaryRepository.totalDurationFormatted

    val completionFraction: Float
        get() = if (chapters.isEmpty()) 0f else completedChapterIds.size.toFloat() / chapters.size.toFloat()
}

class DocumentaryViewModel(application: Application) : AndroidViewModel(application) {

    private val preferencesStore = UserPreferencesStore(application.applicationContext)

    private val _uiState = MutableStateFlow(DocumentaryUiState())
    val uiState: StateFlow<DocumentaryUiState> = _uiState.asStateFlow()

    private val narrationController: NarrationController = NarrationController(
        context = application.applicationContext,
        onReadyChanged = { ready ->
            _uiState.update { state ->
                state.copy(narration = state.narration.copy(isReady = ready))
            }
        },
        onSpeakingStarted = { chapterIdx, paragraphIdx ->
            _uiState.update { state ->
                state.copy(
                    narration = state.narration.copy(
                        isPlaying = true,
                        activeChapterIndex = chapterIdx,
                        activeParagraphIndex = paragraphIdx
                    )
                )
            }
        },
        onParagraphFinished = { chapterIdx, paragraphIdx ->
            handleParagraphCompleted(chapterIdx, paragraphIdx)
        },
        onErrorOrWarning = { warning ->
            _uiState.update { state ->
                state.copy(
                    narration = state.narration.copy(
                        ttsWarning = warning
                    )
                )
            }
        }
    )

    init {
        viewModelScope.launch {
            preferencesStore.preferencesFlow.collect { stored ->
                _uiState.update { state ->
                    state.copy(
                        language = stored.language,
                        completedChapterIds = stored.completedChapterIds,
                        showDirectorCues = stored.showDirectorCues,
                        selectedThumbnailPresetId = stored.selectedThumbnailPresetId,
                        narration = state.narration.copy(speechRate = stored.speechRate)
                    )
                }
            }
        }
    }

    fun toggleLanguage() {
        val next = if (_uiState.value.language == AppLanguage.HINDI) {
            AppLanguage.ENGLISH
        } else {
            AppLanguage.HINDI
        }
        setLanguage(next)
    }

    fun setLanguage(language: AppLanguage) {
        val wasPlaying = _uiState.value.narration.isPlaying
        val currentCh = _uiState.value.narration.activeChapterIndex
        val currentP = _uiState.value.narration.activeParagraphIndex

        _uiState.update { state ->
            state.copy(
                language = language,
                narration = state.narration.copy(ttsWarning = null)
            )
        }
        viewModelScope.launch {
            preferencesStore.setLanguage(language)
        }
        if (wasPlaying) {
            speakCurrentInternal(currentCh, currentP, language, _uiState.value.narration.speechRate)
        }
    }

    fun playOrPause() {
        val state = _uiState.value
        if (state.narration.isPlaying) {
            pauseNarration()
        } else {
            playFrom(state.narration.activeChapterIndex, state.narration.activeParagraphIndex)
        }
    }

    fun playFrom(chapterIndex: Int, paragraphIndex: Int = 0) {
        val chapters = _uiState.value.chapters
        val safeChapterIdx = chapterIndex.coerceIn(0, chapters.lastIndex)
        val chapter = chapters[safeChapterIdx]
        val safeParagraphIdx = paragraphIndex.coerceIn(0, chapter.paragraphs.lastIndex)

        _uiState.update { state ->
            state.copy(
                narration = state.narration.copy(
                    isPlaying = true,
                    activeChapterIndex = safeChapterIdx,
                    activeParagraphIndex = safeParagraphIdx
                )
            )
        }
        speakCurrentInternal(
            chapterIndex = safeChapterIdx,
            paragraphIndex = safeParagraphIdx,
            language = _uiState.value.language,
            speechRate = _uiState.value.narration.speechRate
        )
    }

    fun pauseNarration() {
        narrationController.stop()
        _uiState.update { state ->
            state.copy(narration = state.narration.copy(isPlaying = false))
        }
    }

    fun nextParagraph() {
        val state = _uiState.value
        val chIdx = state.narration.activeChapterIndex
        val pIdx = state.narration.activeParagraphIndex
        val chapter = state.chapters[chIdx]

        val (nextCh, nextP) = when {
            pIdx + 1 < chapter.paragraphs.size -> chIdx to (pIdx + 1)
            chIdx + 1 < state.chapters.size -> {
                markChapterCompleted(chapter.id)
                (chIdx + 1) to 0
            }
            else -> {
                markChapterCompleted(chapter.id)
                pauseNarration()
                return
            }
        }
        if (state.narration.isPlaying) {
            playFrom(nextCh, nextP)
        } else {
            _uiState.update { s ->
                s.copy(
                    narration = s.narration.copy(
                        activeChapterIndex = nextCh,
                        activeParagraphIndex = nextP
                    )
                )
            }
        }
    }

    fun previousParagraph() {
        val state = _uiState.value
        val chIdx = state.narration.activeChapterIndex
        val pIdx = state.narration.activeParagraphIndex

        val (prevCh, prevP) = when {
            pIdx > 0 -> chIdx to (pIdx - 1)
            chIdx > 0 -> {
                val prevChapter = state.chapters[chIdx - 1]
                (chIdx - 1) to prevChapter.paragraphs.lastIndex
            }
            else -> 0 to 0
        }
        if (state.narration.isPlaying) {
            playFrom(prevCh, prevP)
        } else {
            _uiState.update { s ->
                s.copy(
                    narration = s.narration.copy(
                        activeChapterIndex = prevCh,
                        activeParagraphIndex = prevP
                    )
                )
            }
        }
    }

    fun cycleSpeechRate() {
        val rates = listOf(0.75f, 1.0f, 1.25f, 1.5f)
        val current = _uiState.value.narration.speechRate
        val currentIdx = rates.indexOfFirst { kotlin.math.abs(it - current) < 0.05f }
        val nextRate = rates[(currentIdx + 1) % rates.size]
        setSpeechRate(nextRate)
    }

    fun setSpeechRate(rate: Float) {
        val wasPlaying = _uiState.value.narration.isPlaying
        val ch = _uiState.value.narration.activeChapterIndex
        val p = _uiState.value.narration.activeParagraphIndex

        _uiState.update { state ->
            state.copy(narration = state.narration.copy(speechRate = rate))
        }
        viewModelScope.launch {
            preferencesStore.setSpeechRate(rate)
        }
        if (wasPlaying) {
            speakCurrentInternal(ch, p, _uiState.value.language, rate)
        }
    }

    fun dismissTtsWarning() {
        _uiState.update { state ->
            state.copy(narration = state.narration.copy(ttsWarning = null))
        }
    }

    fun markChapterCompleted(chapterId: String) {
        viewModelScope.launch {
            preferencesStore.markChapterCompleted(chapterId)
        }
    }

    fun toggleChapterCompleted(chapterId: String) {
        viewModelScope.launch {
            preferencesStore.toggleChapterCompleted(chapterId)
        }
    }

    fun toggleDirectorCues() {
        val next = !_uiState.value.showDirectorCues
        _uiState.update { it.copy(showDirectorCues = next) }
        viewModelScope.launch {
            preferencesStore.setShowDirectorCues(next)
        }
    }

    fun selectThumbnailPreset(presetId: String) {
        _uiState.update { it.copy(selectedThumbnailPresetId = presetId) }
        viewModelScope.launch {
            preferencesStore.setSelectedThumbnailPreset(presetId)
        }
    }

    fun buildFullFormattedScript(includeCues: Boolean): String {
        val state = _uiState.value
        val lang = state.language
        return buildString {
            appendLine(
                if (lang == AppLanguage.HINDI) {
                    "नेताजी: 1945 का रहस्य — पूर्ण डॉक्यूमेंट्री स्क्रिप्ट (${state.totalDurationFormatted})"
                } else {
                    "NETAJI: THE 1945 MYSTERY — FULL DOCUMENTARY SCRIPT (${state.totalDurationFormatted})"
                }
            )
            appendLine("==================================================")
            appendLine()
            state.chapters.forEach { chapter ->
                appendLine("[${chapter.timecodeRange}] ${chapter.chapterCode.get(lang)} — ${chapter.title.get(lang)}")
                appendLine()
                chapter.paragraphs.forEach { paragraph ->
                    if (includeCues) {
                        appendLine("  [VISUAL] ${paragraph.bRollCue.get(lang)}")
                        appendLine("  [AUDIO]  ${paragraph.audioCue.get(lang)}")
                    }
                    appendLine(paragraph.text.get(lang))
                    appendLine()
                }
            }
        }.trim()
    }

    private fun handleParagraphCompleted(chapterIdx: Int, paragraphIdx: Int) {
        val state = _uiState.value
        if (!state.narration.isPlaying) return
        val chapter = state.chapters.getOrNull(chapterIdx) ?: return

        if (paragraphIdx + 1 < chapter.paragraphs.size) {
            playFrom(chapterIdx, paragraphIdx + 1)
        } else {
            markChapterCompleted(chapter.id)
            if (chapterIdx + 1 < state.chapters.size) {
                playFrom(chapterIdx + 1, 0)
            } else {
                _uiState.update { s ->
                    s.copy(narration = s.narration.copy(isPlaying = false))
                }
            }
        }
    }

    private fun speakCurrentInternal(
        chapterIndex: Int,
        paragraphIndex: Int,
        language: AppLanguage,
        speechRate: Float
    ) {
        val chapter = _uiState.value.chapters.getOrNull(chapterIndex) ?: return
        val paragraph = chapter.paragraphs.getOrNull(paragraphIndex) ?: return
        val started = narrationController.speakParagraph(
            text = paragraph.text.get(language),
            language = language,
            speechRate = speechRate,
            chapterIndex = chapterIndex,
            paragraphIndex = paragraphIndex
        )
        if (!started && !_uiState.value.narration.isReady) {
            _uiState.update { s ->
                s.copy(narration = s.narration.copy(isPlaying = false))
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        narrationController.shutdown()
    }
}
