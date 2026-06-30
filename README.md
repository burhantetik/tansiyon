# BP Tracker (Android, Kotlin + Jetpack Compose)

A local, offline blood-pressure tracking app with **multilanguage support**:
**Turkish (default), English, German, Spanish, and Portuguese.**

## Features

- Manual entry — systolic / diastolic / pulse with a date & time picker
- Photo capture or gallery upload of your meter's display, with **on-device OCR**
  (Google ML Kit) that tries to auto-fill the numbers — always reviewable/editable
  before saving
- Trend chart of your last 30 readings
- Daily reminder notification (toggle + time picker, fully localized)
- Export to CSV or PDF
- Everything stored locally (Room/SQLite) — no account, no cloud

## Multilanguage support

- **Default language is Turkish**, regardless of the phone's system language.
  This is intentional per your request — most language-detection apps would
  follow the *phone's* language, but here the app always opens in Turkish on
  first launch.
- The user can switch to **English, German, Spanish, or Portuguese** at any
  time from **Settings → Language**. The choice is saved and persists across
  app restarts, reminder notifications, and exported CSV/PDF files (column
  headers and report titles are localized too).
- Switching language in Settings immediately recreates the screen so the new
  language takes effect without restarting the app.

### How it works under the hood

- `util/LocaleHelper.kt` is the single source of truth for the chosen
  language. It's persisted in `SharedPreferences` (key defaults to `"tr"`
  if nothing has been chosen yet).
- `BPTrackerApp.attachBaseContext()` and `MainActivity.attachBaseContext()`
  both wrap their base `Context` with `LocaleHelper.wrap(...)`, so **all**
  Compose `stringResource(...)` calls resolve to the chosen language
  consistently across the whole app.
- `ReminderReceiver` (the daily notification) also wraps its context the same
  way, so notifications always match the in-app language choice — even if the
  notification fires while the app isn't open.
- All UI strings live in `res/values*/strings.xml`:
  - `res/values/strings.xml` → **Turkish** (the default/fallback)
  - `res/values-en/strings.xml` → English
  - `res/values-de/strings.xml` → German
  - `res/values-es/strings.xml` → Spanish
  - `res/values-pt/strings.xml` → Portuguese

### Adding another language later

1. Create `res/values-<lang code>/strings.xml` (e.g. `values-fr` for French),
   copy the keys from `res/values-en/strings.xml`, and translate the values.
2. Add a `LanguageOption("fr", R.string.lang_french)` entry to
   `languageOptions` in `SettingsScreen.kt`, plus a `lang_french` string in
   every `strings.xml` file (so the language picker itself stays translated).
3. Add `"fr"` to `LocaleHelper.SUPPORTED_LANGUAGES`.

## How to open and run

1. Install **Android Studio** (latest stable).
2. `File > Open` → select this `BPTracker` folder.
3. Let Gradle sync (needs internet the first time to fetch dependencies).
4. Run on a device/emulator with **Android 8.0 (API 26)+**.

No backend, API keys, or signing setup needed.

## Project layout

```
app/src/main/java/com/example/bptracker/
├── data/         Room entity, DAO, database, repository
├── ocr/          ML Kit text-recognition wrapper + parsing heuristics
├── viewmodel/    BpViewModel
├── reminder/     AlarmManager scheduling + BroadcastReceivers
├── export/       CSV and PDF export (localized headers)
├── util/         LocaleHelper (language switching), DateUtils
├── ui/
│   ├── screens/      HistoryScreen, AddEditScreen, SettingsScreen (language picker here)
│   ├── components/   BpTrendChart, ReadingItem
│   ├── navigation/   Compose NavHost
│   └── theme/        Material3 theme
├── MainActivity.kt
└── BPTrackerApp.kt
app/src/main/res/
├── values/         strings.xml → Turkish (default)
├── values-en/      strings.xml → English
├── values-de/      strings.xml → German
├── values-es/      strings.xml → Spanish
└── values-pt/      strings.xml → Portuguese
```

## Notes

- **OCR accuracy** varies by monitor brand/display — always shown to the user
  for confirmation before saving.
- **Exact alarms** on Android 12+ need a one-time permission grant; the app
  prompts automatically when reminders are turned on.
- **BP category labels** (Normal/Elevated/High, etc.) are based on common
  clinical reference ranges, shown for context only — not medical advice.
- **App icon** is a simple placeholder; swap via Android Studio's Image Asset
  tool whenever you'd like a real one.
