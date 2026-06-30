package com.example.bptracker.ocr;

/**
 * Runs on-device text recognition (ML Kit) on a photo of a blood-pressure
 * monitor display and tries to pull out systolic / diastolic / pulse.
 *
 * 1. Look for an explicit "120/80" style pattern -> high confidence.
 * 2. Otherwise, collect all 2-3 digit numbers found in the image and assume
 *   the largest plausible value is systolic, the next is diastolic, and the
 *   closest-to-typical-resting value is pulse.
 *
 * The caller should always let the user confirm/edit the result before
 * saving, since OCR on small seven-segment displays isn't perfectly reliable.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J+\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0002\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/example/bptracker/ocr/OcrHelper;", "", "()V", "numberPattern", "Lkotlin/text/Regex;", "slashPattern", "findPulseExcluding", "", "text", "", "sys", "dia", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer;", "parse", "Lcom/example/bptracker/ocr/OcrResult;", "plausibleDiastolic", "", "n", "plausiblePulse", "plausibleSystolic", "recognize", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runTextRecognition", "app_debug"})
public final class OcrHelper {
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex slashPattern = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex numberPattern = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.bptracker.ocr.OcrHelper INSTANCE = null;
    
    private OcrHelper() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object recognize(@org.jetbrains.annotations.NotNull()
    android.graphics.Bitmap bitmap, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.bptracker.ocr.OcrResult> $completion) {
        return null;
    }
    
    private final java.lang.Object runTextRecognition(android.graphics.Bitmap bitmap, kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.bptracker.ocr.OcrResult parse(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return null;
    }
    
    private final java.lang.Integer findPulseExcluding(java.lang.String text, java.lang.Integer sys, java.lang.Integer dia) {
        return null;
    }
    
    private final boolean plausibleSystolic(int n) {
        return false;
    }
    
    private final boolean plausibleDiastolic(int n) {
        return false;
    }
    
    private final boolean plausiblePulse(int n) {
        return false;
    }
}