package com.example.bptracker.util;

/**
 * Controls which language the app's UI is shown in.
 *
 * The app defaults to Turkish ("tr") regardless of the phone's system
 * language, but the user can switch to English, German, Spanish, or
 * Portuguese from the Settings screen. The choice is persisted and applied
 * on every screen, every notification, and after app restarts.
 *
 * Usage:
 * - Application.attachBaseContext() and Activity.attachBaseContext() both
 *   call LocaleHelper.wrap(base) so resources resolve in the chosen language
 * - BroadcastReceivers (e.g. the daily reminder) call LocaleHelper.wrap(context)
 *   before building any string resource so the notification text matches too
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0012"}, d2 = {"Lcom/example/bptracker/util/LocaleHelper;", "", "()V", "DEFAULT_LANGUAGE", "", "KEY_LANG", "PREFS", "SUPPORTED_LANGUAGES", "", "getSUPPORTED_LANGUAGES", "()Ljava/util/List;", "getPersistedLanguage", "context", "Landroid/content/Context;", "setPersistedLanguage", "", "languageCode", "wrap", "app_debug"})
public final class LocaleHelper {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DEFAULT_LANGUAGE = "tr";
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> SUPPORTED_LANGUAGES = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS = "app_locale_prefs";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_LANG = "lang";
    @org.jetbrains.annotations.NotNull()
    public static final com.example.bptracker.util.LocaleHelper INSTANCE = null;
    
    private LocaleHelper() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getSUPPORTED_LANGUAGES() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPersistedLanguage(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void setPersistedLanguage(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String languageCode) {
    }
    
    /**
     * Wraps [context] so its resources resolve using the chosen app language.
     */
    @org.jetbrains.annotations.NotNull()
    public final android.content.Context wrap(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
}