package com.example.audio

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.example.model.AppLanguage
import com.example.model.LocalizedText
import java.util.Locale

class NarrationController(
    context: Context,
    private val onReadyChanged: (Boolean) -> Unit,
    private val onSpeakingStarted: (chapterIndex: Int, paragraphIndex: Int) -> Unit,
    private val onParagraphFinished: (chapterIndex: Int, paragraphIndex: Int) -> Unit,
    private val onErrorOrWarning: (LocalizedText?) -> Unit
) {
    private val mainHandler = Handler(Looper.getMainLooper())
    private var tts: TextToSpeech? = null
    private var isInitialized = false
    private var activeGenerationId = 0L

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            isInitialized = (status == TextToSpeech.SUCCESS)
            if (isInitialized) {
                setupListener()
                mainHandler.post { onReadyChanged(true) }
            } else {
                mainHandler.post {
                    onReadyChanged(false)
                    onErrorOrWarning(
                        LocalizedText(
                            hindi = "इस डिवाइस पर ऑडियो नैरेशन इंजन उपलब्ध नहीं है। आप स्क्रिप्ट पढ़ या टेलीप्रॉम्प्टर उपयोग कर सकते हैं।",
                            english = "Text-to-Speech engine is unavailable on this device. You can still read chapters and use the teleprompter."
                        )
                    )
                }
            }
        }
    }

    private fun setupListener() {
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                val parsed = parseUtteranceId(utteranceId) ?: return
                if (parsed.generationId != activeGenerationId) return
                mainHandler.post {
                    onSpeakingStarted(parsed.chapterIndex, parsed.paragraphIndex)
                }
            }

            override fun onDone(utteranceId: String?) {
                val parsed = parseUtteranceId(utteranceId) ?: return
                if (parsed.generationId != activeGenerationId) return
                mainHandler.post {
                    onParagraphFinished(parsed.chapterIndex, parsed.paragraphIndex)
                }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                val parsed = parseUtteranceId(utteranceId) ?: return
                if (parsed.generationId != activeGenerationId) return
                mainHandler.post {
                    onErrorOrWarning(
                        LocalizedText(
                            hindi = "नैरेशन चलाने में समस्या आई। कृपया डिवाइस की Text-to-Speech सेटिंग जांचें।",
                            english = "Audio narration encountered an error. Please verify your device's Text-to-Speech voice data."
                        )
                    )
                }
            }
        })
    }

    fun speakParagraph(
        text: String,
        language: AppLanguage,
        speechRate: Float,
        chapterIndex: Int,
        paragraphIndex: Int
    ): Boolean {
        val engine = tts
        if (!isInitialized || engine == null) {
            onErrorOrWarning(
                LocalizedText(
                    hindi = "ऑडियो नैरेशन अभी तैयार हो रहा है, कृपया एक क्षण प्रतीक्षा करें।",
                    english = "Audio narration is still initializing. Please try again in a moment."
                )
            )
            return false
        }

        val localeReady = applyLocale(engine, language)
        engine.setSpeechRate(speechRate.coerceIn(0.75f, 1.5f))
        engine.setPitch(0.96f)

        activeGenerationId += 1
        val utteranceId = "${activeGenerationId}:${chapterIndex}:${paragraphIndex}"
        val speakResult = engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)

        if (speakResult == TextToSpeech.ERROR) {
            onErrorOrWarning(
                LocalizedText(
                    hindi = "वॉइस प्लेबैक शुरू नहीं हो सका। कृपया भाषा बदलें या TTS वॉइस पैक जांचें।",
                    english = "Could not start voice playback. Try switching narration language or installing TTS voice data."
                )
            )
            return false
        }
        return localeReady || speakResult == TextToSpeech.SUCCESS
    }

    private fun applyLocale(engine: TextToSpeech, language: AppLanguage): Boolean {
        return when (language) {
            AppLanguage.HINDI -> {
                val hiLocale = Locale("hi", "IN")
                val result = engine.setLanguage(hiLocale)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    onErrorOrWarning(
                        LocalizedText(
                            hindi = "डिवाइस पर ऑफ़लाइन हिन्दी TTS वॉइस डेटा नहीं मिला। बेहतर उच्चारण के लिए Android सेटिंग में Hindi (India) वॉइस डाउनलोड करें या EN मोड चुनें।",
                            english = "Offline Hindi (hi-IN) TTS voice data is not installed on this device. Install Hindi voice in Android Speech Settings or toggle to EN."
                        )
                    )
                    false
                } else {
                    onErrorOrWarning(null)
                    true
                }
            }

            AppLanguage.ENGLISH -> {
                val enInResult = engine.setLanguage(Locale("en", "IN"))
                if (enInResult == TextToSpeech.LANG_MISSING_DATA || enInResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                    engine.setLanguage(Locale.US)
                }
                onErrorOrWarning(null)
                true
            }
        }
    }

    fun stop() {
        activeGenerationId += 1
        tts?.stop()
    }

    fun shutdown() {
        activeGenerationId += 1
        tts?.stop()
        tts?.shutdown()
        tts = null
        isInitialized = false
    }

    private data class ParsedUtterance(
        val generationId: Long,
        val chapterIndex: Int,
        val paragraphIndex: Int
    )

    private fun parseUtteranceId(raw: String?): ParsedUtterance? {
        if (raw.isNullOrBlank()) return null
        val parts = raw.split(":")
        if (parts.size != 3) return null
        val gen = parts[0].toLongOrNull() ?: return null
        val ch = parts[1].toIntOrNull() ?: return null
        val p = parts[2].toIntOrNull() ?: return null
        return ParsedUtterance(gen, ch, p)
    }
}
