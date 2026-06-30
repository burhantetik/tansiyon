package com.example.bptracker.ui.screens

import android.app.AlarmManager
import android.app.Activity
import android.app.TimePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.bptracker.MainActivity
import com.example.bptracker.R
import com.example.bptracker.reminder.ReminderScheduler
import com.example.bptracker.util.LocaleHelper

private data class LanguageOption(val code: String, val labelRes: Int)

private val languageOptions = listOf(
    LanguageOption("tr", R.string.lang_turkish),
    LanguageOption("en", R.string.lang_english),
    LanguageOption("de", R.string.lang_german),
    LanguageOption("es", R.string.lang_spanish),
    LanguageOption("pt", R.string.lang_portuguese)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var enabled by remember { mutableStateOf(ReminderScheduler.isEnabled(context)) }
    var hour by remember { mutableStateOf(ReminderScheduler.getHour(context)) }
    var minute by remember { mutableStateOf(ReminderScheduler.getMinute(context)) }
    var currentLang by remember { mutableStateOf(LocaleHelper.getPersistedLanguage(context)) }
    var languageMenuExpanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.settings_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = stringResource(R.string.action_back))
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // --- Language picker ---
            Text(stringResource(R.string.settings_language))
            Row {
                OutlinedButton(onClick = { languageMenuExpanded = true }) {
                    val current = languageOptions.first { it.code == currentLang }
                    Text(stringResource(current.labelRes))
                }
                DropdownMenu(expanded = languageMenuExpanded, onDismissRequest = { languageMenuExpanded = false }) {
                    languageOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(stringResource(option.labelRes)) },
                            onClick = {
                                languageMenuExpanded = false
                                if (option.code != currentLang) {
                                    currentLang = option.code
                                    LocaleHelper.setPersistedLanguage(context, option.code)
                                    (context as? Activity)?.let { activity ->
                                        if (activity is MainActivity) {
                                            activity.applyLanguageChange()
                                        } else {
                                            activity.recreate()
                                        }
                                    }
                                }
                            }
                        )
                    }
                }
            }

            // --- Reminder ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(stringResource(R.string.settings_daily_reminder))
                Switch(checked = enabled, onCheckedChange = { checked ->
                    enabled = checked
                    if (checked) {
                        ReminderScheduler.schedule(context, hour, minute)
                        maybeRequestExactAlarmPermission(context)
                    } else {
                        ReminderScheduler.cancel(context)
                    }
                })
            }

            Button(
                enabled = enabled,
                onClick = {
                    TimePickerDialog(
                        context,
                        { _, h, m ->
                            hour = h; minute = m
                            ReminderScheduler.schedule(context, h, m)
                        },
                        hour, minute, true
                    ).show()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.settings_reminder_time_format, hour, minute))
            }

            Text(stringResource(R.string.settings_bp_disclaimer))
        }
    }
}

private fun maybeRequestExactAlarmPermission(context: android.content.Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val alarmManager = context.getSystemService(android.content.Context.ALARM_SERVICE) as AlarmManager
        if (!alarmManager.canScheduleExactAlarms()) {
            val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                data = Uri.parse("package:${context.packageName}")
            }
            context.startActivity(intent)
        }
    }
}
