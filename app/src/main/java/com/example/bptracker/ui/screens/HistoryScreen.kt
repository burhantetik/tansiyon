package com.example.bptracker.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.bptracker.R
import com.example.bptracker.export.CsvExporter
import com.example.bptracker.export.PdfExporter
import com.example.bptracker.ui.components.BpTrendChart
import com.example.bptracker.ui.components.ReadingItem
import com.example.bptracker.viewmodel.BpViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    onAddNew: () -> Unit,
    onEdit: (Long) -> Unit,
    onSettings: () -> Unit,
    viewModel: BpViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val context = LocalContext.current
    val readings by viewModel.readings.collectAsState()

    val csvLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("text/csv")
    ) { uri: Uri? -> uri?.let { CsvExporter.export(context, it, readings) } }

    val pdfLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri: Uri? -> uri?.let { PdfExporter.export(context, it, readings) } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.history_title)) },
                actions = {
                    IconButton(onClick = onSettings) {
                        Icon(Icons.Filled.Settings, contentDescription = stringResource(R.string.action_settings))
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddNew) {
                Icon(Icons.Filled.Add, contentDescription = stringResource(R.string.action_add_reading))
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            item {
                BpTrendChart(readings = readings.take(30).reversed())
            }
            item {
                Column(modifier = Modifier.padding(vertical = 12.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { csvLauncher.launch("bp_readings.csv") }) {
                            Text(stringResource(R.string.export_csv))
                        }
                        OutlinedButton(onClick = { pdfLauncher.launch("bp_readings.pdf") }) {
                            Text(stringResource(R.string.export_pdf))
                        }
                    }
                }
            }
            if (readings.isEmpty()) {
                item { Text(stringResource(R.string.no_readings_yet)) }
            }
            items(readings) { reading ->
                ReadingItem(
                    reading = reading,
                    onClick = { onEdit(reading.id) },
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
    }
}
