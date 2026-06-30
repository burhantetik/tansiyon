package com.example.bptracker.util

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

/**
 * Controls which language the app's UI is shown in.
 *
 * The app defaults to Turkish ("tr") regardless of the phone's system
 * language, but the user can switch to English, German, Spanish, or
 * Portuguese from the Settings screen. The choice is persisted and applied
 * on every screen, every notification, and after app restarts.
 *
 * Usage:
 *  - Application.attachBaseContext() and Activity.attachBaseContext() both
 *    call LocaleHelper.wrap(base) so resources resolve in the chosen language
 *  - BroadcastReceivers (e.g. the daily reminder) call LocaleHelper.wrap(context)
 *    before building any string resource so the notification text matches too
 */
object LocaleHelper {

    const val DEFAULT_LANGUAGE = "tr"

    val SUPPORTED_LANGUAGES = listOf("tr", "en", "de", "es", "pt")

    private const val PREFS = "app_locale_prefs"
    private const val KEY_LANG = "lang"

    fun getPersistedLanguage(context: Context): String {
        val saved = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_LANG, null)
        return saved ?: DEFAULT_LANGUAGE
    }

    fun setPersistedLanguage(context: Context, languageCode: String) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_LANG, languageCode)
            .apply()
    }

    /** Wraps [context] so its resources resolve using the chosen app language. */
    fun wrap(context: Context): Context {
        val lang = getPersistedLanguage(context)
        val locale = Locale(lang)
        Locale.setDefault(locale)

        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        config.setLayoutDirection(locale)

        return context.createConfigurationContext(config)
    }
}
