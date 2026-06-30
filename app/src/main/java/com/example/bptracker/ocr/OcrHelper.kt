package com.example.bptracker.ocr

import android.graphics.Bitmap
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

/** Result of attempting to read BP numbers off a meter photo. */
data class OcrResult(
    val systolic: Int?,
    val diastolic: Int?,
    val pulse: Int?,
    val rawText: String
)

/**
 * Runs on-device text recognition (ML Kit) on a photo of a blood-pressure
 * monitor display and tries to pull out systolic / diastolic / pulse.
 *
 * 1. Look for an explicit "120/80" style pattern -> high confidence.
 * 2. Otherwise, collect all 2-3 digit numbers found in the image and assume
 *    the largest plausible value is systolic, the next is diastolic, and the
 *    closest-to-typical-resting value is pulse.
 *
 * The caller should always let the user confirm/edit the result before
 * saving, since OCR on small seven-segment displays isn't perfectly reliable.
 */
object OcrHelper {

    private val slashPattern = Regex("""(\d{2,3})\s*/\s*(\d{2,3})""")
    private val numberPattern = Regex("""\b\d{2,3}\b""")

    suspend fun recognize(bitmap: Bitmap): OcrResult {
        val text = runTextRecognition(bitmap)
        return parse(text)
    }

    private suspend fun runTextRecognition(bitmap: Bitmap): String =
        suspendCancellableCoroutine { cont ->
            val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
            val image = InputImage.fromBitmap(bitmap, 0)
            recognizer.process(image)
                .addOnSuccessListener { result -> cont.resume(result.text) }
                .addOnFailureListener { e -> cont.resumeWithException(e) }
        }

    fun parse(text: String): OcrResult {
        slashPattern.find(text)?.let { match ->
            val sys = match.groupValues[1].toIntOrNull()
            val dia = match.groupValues[2].toIntOrNull()
            if (sys != null && dia != null && plausibleSystolic(sys) && plausibleDiastolic(dia)) {
                val pulse = findPulseExcluding(text, sys, dia)
                return OcrResult(sys, dia, pulse, text)
            }
        }

        val candidates = numberPattern.findAll(text)
            .mapNotNull { it.value.toIntOrNull() }
            .distinct()
            .toList()

        val sys = candidates.filter { plausibleSystolic(it) }.sortedDescending().firstOrNull()
        val dia = candidates.filter { plausibleDiastolic(it) && it != sys }.sortedDescending().firstOrNull()
        val pulse = candidates
            .filter { it != sys && it != dia && plausiblePulse(it) }
            .minByOrNull { kotlin.math.abs(it - 75) }

        return OcrResult(sys, dia, pulse, text)
    }

    private fun findPulseExcluding(text: String, sys: Int?, dia: Int?): Int? {
        val all = numberPattern.findAll(text).mapNotNull { it.value.toIntOrNull() }
        return all.filter { it != sys && it != dia && plausiblePulse(it) }
            .minByOrNull { kotlin.math.abs(it - 75) }
    }

    private fun plausibleSystolic(n: Int) = n in 70..260
    private fun plausibleDiastolic(n: Int) = n in 40..150
    private fun plausiblePulse(n: Int) = n in 30..220
}
