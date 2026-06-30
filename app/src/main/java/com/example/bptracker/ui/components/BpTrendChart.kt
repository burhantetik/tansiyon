package com.example.bptracker.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.bptracker.R
import com.example.bptracker.data.BpReading
import com.example.bptracker.ui.theme.DiastolicBlue
import com.example.bptracker.ui.theme.PulseGreen
import com.example.bptracker.ui.theme.SystolicRed

@Composable
fun BpTrendChart(readings: List<BpReading>, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Row {
            Legend(color = SystolicRed, label = stringResource(R.string.legend_systolic))
            Legend(color = DiastolicBlue, label = stringResource(R.string.legend_diastolic))
            Legend(color = PulseGreen, label = stringResource(R.string.legend_pulse))
        }
        if (readings.size < 2) {
            Box(
                modifier = Modifier.fillMaxWidth().height(180.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(stringResource(R.string.chart_empty_state))
            }
            return@Column
        }

        val ordered = readings.sortedBy { it.timestamp }
        val allValues = ordered.flatMap { listOfNotNull(it.systolic, it.diastolic, it.pulse) }
        val minValue = (allValues.minOrNull() ?: 40) - 10
        val maxValue = (allValues.maxOrNull() ?: 180) + 10

        Canvas(modifier = Modifier.fillMaxWidth().height(220.dp).padding(top = 8.dp)) {
            val widthStep = size.width / (ordered.size - 1).coerceAtLeast(1)

            fun yFor(value: Int): Float {
                val range = (maxValue - minValue).coerceAtLeast(1)
                val fraction = (value - minValue).toFloat() / range
                return size.height - (fraction * size.height)
            }

            fun drawSeries(values: List<Int?>, color: Color) {
                var previous: Offset? = null
                values.forEachIndexed { index, value ->
                    if (value == null) {
                        previous = null
                        return@forEachIndexed
                    }
                    val point = Offset(index * widthStep, yFor(value))
                    drawCircle(color = color, radius = 4f, center = point)
                    previous?.let { p -> drawLine(color, p, point, strokeWidth = 3f, cap = StrokeCap.Round) }
                    previous = point
                }
            }

            drawSeries(ordered.map { it.systolic }, SystolicRed)
            drawSeries(ordered.map { it.diastolic }, DiastolicBlue)
            drawSeries(ordered.map { it.pulse }, PulseGreen)
        }
    }
}

@Composable
private fun Legend(color: Color, label: String) {
    Row(modifier = Modifier.padding(end = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(10.dp)) {
            Canvas(modifier = Modifier.size(10.dp)) {
                drawCircle(color = color, radius = size.minDimension / 2)
            }
        }
        Text(text = label, modifier = Modifier.padding(start = 4.dp))
    }
}
