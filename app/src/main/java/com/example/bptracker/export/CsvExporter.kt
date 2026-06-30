package com.example.bptracker.export

import android.content.Context
import android.net.Uri
import com.example.bptracker.R
import com.example.bptracker.data.BpReading
import com.example.bptracker.util.DateUtils
import java.io.OutputStreamWriter

object CsvExporter {

    fun export(context: Context, uri: Uri, readings: List<BpReading>) {
        context.contentResolver.openOutputStream(uri)?.use { out ->
            OutputStreamWriter(out).use { writer ->
                writer.append(context.getString(R.string.csv_col_date)).append(',')
                writer.append(context.getString(R.string.csv_col_time)).append(',')
                writer.append(context.getString(R.string.csv_col_systolic)).append(',')
                writer.append(context.getString(R.string.csv_col_diastolic)).append(',')
                writer.append(context.getString(R.string.csv_col_pulse)).append(',')
                writer.append(context.getString(R.string.csv_col_note)).append('\n')

                readings.sortedBy { it.timestamp }.forEach { r ->
                    writer.append(DateUtils.formatDate(r.timestamp)).append(',')
                    writer.append(DateUtils.formatTime(r.timestamp)).append(',')
                    writer.append(r.systolic.toString()).append(',')
                    writer.append(r.diastolic.toString()).append(',')
                    writer.append((r.pulse?.toString() ?: "")).append(',')
                    writer.append(escapeCsv(r.note ?: ""))
                    writer.append('\n')
                }
            }
        }
    }

    private fun escapeCsv(value: String): String {
        return if (value.contains(',') || value.contains('"') || value.contains('\n')) {
            "\"" + value.replace("\"", "\"\"") + "\""
        } else value
    }
}
