package com.example.bptracker

import android.Manifest
import android.content.Context
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.bptracker.ui.navigation.BPNavGraph
import com.example.bptracker.ui.screens.SplashScreen
import com.example.bptracker.ui.theme.BPTrackerTheme
import com.example.bptracker.util.LocaleHelper

class MainActivity : ComponentActivity() {

    private val requestNotificationPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { }

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(LocaleHelper.wrap(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestNotificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        }

        setContent {

            BPTrackerTheme {

                var showSplash by remember {
                    mutableStateOf(true)
                }

                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {

                    if (showSplash) {

                        SplashScreen(
                            onFinished = {
                                showSplash = false
                            }
                        )

                    } else {

                        BPNavGraph()

                    }

                }

            }

        }
    }

    /** Tears down and recreates the activity so a new language takes effect immediately. */
    fun applyLanguageChange() {
        recreate()
    }
}