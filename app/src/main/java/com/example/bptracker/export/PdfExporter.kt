package com.example.bptracker.export

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.net.Uri
import com.example.bptracker.R
import com.example.bptracker.data.BpReading
import com.example.bptracker.util.DateUtils

object PdfExporter {

    private const val PAGE_WIDTH = 595
    private const val PAGE_HEIGHT = 842
    private const val MARGIN = 40f
    private const val ROW_HEIGHT = 22f

    fun export(context: Context, uri: Uri, readings: List<BpReading>) {
        val document = PdfDocument()
        val sorted = readings.sortedByDescending { it.timestamp }

        val titlePaint = Paint().apply { textSize = 18f; isFakeBoldText = true; color = Color.BLACK }
        val headerPaint = Paint().apply { textSize = 11f; isFakeBoldText = true; color = Color.BLACK }
        val rowPaint = Paint().apply { textSize = 11f; color = Color.BLACK }
        val linePaint = Paint().apply { color = Color.LTGRAY; strokeWidth = 1f }

        val columns = listOf(
            context.getString(R.string.pdf_col_date) to MARGIN,
            context.getString(R.string.pdf_col_time) to MARGIN + 90f,
            context.getString(R.string.pdf_col_sys) to MARGIN + 180f,
            context.getString(R.string.pdf_col_dia) to MARGIN + 230f,
            context.getString(R.string.pdf_col_pulse) to MARGIN + 280f,
            context.getString(R.string.pdf_col_note) to MARGIN + 340f
        )

        var pageNumber = 1
        var rowIndex = 0

        while (rowIndex == 0 || rowIndex < sorted.size) {
            val pageInfo = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNumber).create()
            val page = document.startPage(pageInfo)
            val canvas: Canvas = page.canvas

            var y = MARGIN
            if (pageNumber == 1) {
                canvas.drawText(context.getString(R.string.pdf_report_title), MARGIN, y, titlePaint)
                y += 28f
            }
            columns.forEach { (label, x) -> canvas.drawText(label, x, y, headerPaint) }
            y += 6f
            canvas.drawLine(MARGIN, y, PAGE_WIDTH - MARGIN, y, linePaint)
            y += ROW_HEIGHT

            val maxRowsThisPage = ((PAGE_HEIGHT - MARGIN - y) / ROW_HEIGHT).toInt()
            var rowsOnPage = 0

            while (rowIndex < sorted.size && rowsOnPage < maxRowsThisPage) {
                val r = sorted[rowIndex]
                canvas.drawText(DateUtils.formatDate(r.timestamp), columns[0].second, y, rowPaint)
                canvas.drawText(DateUtils.formatTime(r.timestamp), columns[1].second, y, rowPaint)
                canvas.drawText(r.systolic.toString(), columns[2].second, y, rowPaint)
                canvas.drawText(r.diastolic.toString(), columns[3].second, y, rowPaint)
                canvas.drawText(r.pulse?.toString() ?: "-", columns[4].second, y, rowPaint)
                canvas.drawText((r.note ?: "").take(28), columns[5].second, y, rowPaint)
                y += ROW_HEIGHT
                rowIndex++
                rowsOnPage++
            }

            document.finishPage(page)
            pageNumber++

            if (sorted.isEmpty()) break
        }

        context.contentResolver.openOutputStream(uri)?.use { out -> document.writeTo(out) }
        document.close()
    }
}
