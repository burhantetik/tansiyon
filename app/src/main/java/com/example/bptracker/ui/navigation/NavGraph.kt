package com.example.bptracker.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.bptracker.ui.screens.AddEditScreen
import com.example.bptracker.ui.screens.HistoryScreen
import com.example.bptracker.ui.screens.SettingsScreen

object Routes {
    const val HISTORY = "history"
    const val SETTINGS = "settings"
    const val ADD_EDIT = "add_edit"
    const val ADD_EDIT_WITH_ID = "add_edit?readingId={readingId}"
}

@Composable
fun BPNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HISTORY) {
        composable(Routes.HISTORY) {
            HistoryScreen(
                onAddNew = { navController.navigate(Routes.ADD_EDIT) },
                onEdit = { id -> navController.navigate("${Routes.ADD_EDIT}?readingId=$id") },
                onSettings = { navController.navigate(Routes.SETTINGS) }
            )
        }
        composable(
            route = Routes.ADD_EDIT_WITH_ID,
            arguments = listOf(navArgument("readingId") {
                type = NavType.LongType
                defaultValue = 0L
            })
        ) { backStackEntry ->
            val readingId = backStackEntry.arguments?.getLong("readingId") ?: 0L
            AddEditScreen(
                readingId = if (readingId == 0L) null else readingId,
                onDone = { navController.popBackStack() }
            )
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}
