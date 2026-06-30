package com.example.bptracker.ui.screens

import android.graphics.Bitmap
import android.net.Uri
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import coil.compose.rememberAsyncImagePainter
import com.example.bptracker.R
import com.example.bptracker.data.BpReading
import com.example.bptracker.ocr.OcrHelper
import com.example.bptracker.util.DateUtils
import com.example.bptracker.viewmodel.BpViewModel
import kotlinx.coroutines.launch
import java.io.File
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditScreen(
    readingId: Long?,
    onDone: () -> Unit,
    viewModel: BpViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var existing by remember { mutableStateOf<BpReading?>(null) }
    var systolic by rememberSaveable { mutableStateOf("") }
    var diastolic by rememberSaveable { mutableStateOf("") }
    var pulse by rememberSaveable { mutableStateOf("") }
    var note by rememberSaveable { mutableStateOf("") }
    var timestamp by rememberSaveable { mutableStateOf(System.currentTimeMillis()) }
    var photoPath by rememberSaveable { mutableStateOf<String?>(null) }
    var isRunningOcr by remember { mutableStateOf(false) }
    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }

    LaunchedEffect(readingId) {
        if (readingId != null) {
            val r = viewModel.getById(readingId)
            existing = r
            r?.let {
                systolic = it.systolic.toString()
                diastolic = it.diastolic.toString()
                pulse = it.pulse?.toString() ?: ""
                note = it.note ?: ""
                timestamp = it.timestamp
                photoPath = it.photoPath
            }
        }
    }

    fun runOcrOn(uri: Uri) {
        isRunningOcr = true
        scope.launch {
            try {
                val bitmap: Bitmap = if (android.os.Build.VERSION.SDK_INT >= 28) {
                    val source = android.graphics.ImageDecoder.createSource(context.contentResolver, uri)
                    android.graphics.ImageDecoder.decodeBitmap(source)
                } else {
                    @Suppress("DEPRECATION")
                    MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
                }
                val result = OcrHelper.recognize(bitmap)
                result.systolic?.let { systolic = it.toString() }
                result.diastolic?.let { diastolic = it.toString() }
                result.pulse?.let { pulse = it.toString() }
            } catch (_: Exception) {
                // OCR failed silently; user can still type values in manually.
            } finally {
                isRunningOcr = false
            }
        }
    }

    fun persistPhoto(sourceUri: Uri) {
        val dir = File(context.filesDir, "bp_photos").apply { mkdirs() }
        val destFile = File(dir, "photo_${System.currentTimeMillis()}.jpg")
        context.contentResolver.openInputStream(sourceUri)?.use { input ->
            destFile.outputStream().use { output -> input.copyTo(output) }
        }
        photoPath = destFile.absolutePath
        runOcrOn(Uri.fromFile(destFile))
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? -> uri?.let { persistPhoto(it) } }

    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success: Boolean -> if (success) pendingCameraUri?.let { persistPhoto(it) } }

    fun launchCamera() {
        val dir = File(context.cacheDir, "bp_cache").apply { mkdirs() }
        val file = File(dir, "capture_${System.currentTimeMillis()}.jpg")
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        pendingCameraUri = uri
        cameraLauncher.launch(uri)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (readingId == null) stringResource(R.string.title_new_reading) else stringResource(R.string.title_edit_reading)) },
                navigationIcon = {
                    IconButton(onClick = onDone) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = stringResource(R.string.action_back))
                    }
                },
                actions = {
                    if (existing != null) {
                        IconButton(onClick = { existing?.let { viewModel.delete(it) }; onDone() }) {
                            Icon(Icons.Filled.Delete, contentDescription = stringResource(R.string.action_delete))
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DateTimePicker(timestamp = timestamp, onChange = { timestamp = it })

            OutlinedTextField(
                value = systolic, onValueChange = { systolic = it.filter(Char::isDigit) },
                label = { Text(stringResource(R.string.label_systolic)) }, modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = diastolic, onValueChange = { diastolic = it.filter(Char::isDigit) },
                label = { Text(stringResource(R.string.label_diastolic)) }, modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = pulse, onValueChange = { pulse = it.filter(Char::isDigit) },
                label = { Text(stringResource(R.string.label_pulse)) }, modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = note, onValueChange = { note = it },
                label = { Text(stringResource(R.string.label_note)) }, modifier = Modifier.fillMaxWidth()
            )

            Text(stringResource(R.string.label_photo_section))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { launchCamera() }) { Text(stringResource(R.string.action_take_photo)) }
                OutlinedButton(onClick = { galleryLauncher.launch("image/*") }) { Text(stringResource(R.string.action_choose_gallery)) }
            }

            if (isRunningOcr) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CircularProgressIndicator(modifier = Modifier.height(20.dp))
                    Text(stringResource(R.string.ocr_running))
                }
            }

            photoPath?.let { path ->
                Image(
                    painter = rememberAsyncImagePainter(File(path)),
                    contentDescription = stringResource(R.string.desc_reading_photo),
                    modifier = Modifier.fillMaxWidth().height(200.dp),
                    contentScale = ContentScale.Fit
                )
                Text(stringResource(R.string.ocr_disclaimer), style = MaterialTheme.typography.bodySmall)
            }

            Button(
                onClick = {
                    val sys = systolic.toIntOrNull()
                    val dia = diastolic.toIntOrNull()
                    if (sys != null && dia != null) {
                        val reading = BpReading(
                            id = existing?.id ?: 0L,
                            systolic = sys,
                            diastolic = dia,
                            pulse = pulse.toIntOrNull(),
                            timestamp = timestamp,
                            photoPath = photoPath,
                            note = note.ifBlank { null }
                        )
                        viewModel.save(reading) { onDone() }
                    }
                },
                enabled = systolic.toIntOrNull() != null && diastolic.toIntOrNull() != null,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.action_save))
            }
        }
    }
}

@Composable
private fun DateTimePicker(timestamp: Long, onChange: (Long) -> Unit) {
    val context = LocalContext.current
    val calendar = remember(timestamp) { Calendar.getInstance().apply { timeInMillis = timestamp } }

    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(onClick = {
            android.app.DatePickerDialog(
                context,
                { _, year, month, day ->
                    val cal = Calendar.getInstance().apply { timeInMillis = timestamp }
                    cal.set(year, month, day)
                    onChange(cal.timeInMillis)
                },
                calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }) {
            Text(DateUtils.formatDate(timestamp))
        }

        OutlinedButton(onClick = {
            android.app.TimePickerDialog(
                context,
                { _, hour, minute ->
                    val cal = Calendar.getInstance().apply { timeInMillis = timestamp }
                    cal.set(Calendar.HOUR_OF_DAY, hour)
                    cal.set(Calendar.MINUTE, minute)
                    onChange(cal.timeInMillis)
                },
                calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true
            ).show()
        }) {
            Text(DateUtils.formatTime(timestamp))
        }
    }
}
