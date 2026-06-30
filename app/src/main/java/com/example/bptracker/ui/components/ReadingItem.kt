package com.example.bptracker.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.bptracker.R
import com.example.bptracker.data.BpReading
import com.example.bptracker.util.DateUtils

enum class BpCategory { NORMAL, ELEVATED, STAGE1, STAGE2, CRISIS }

fun categoryFor(systolic: Int, diastolic: Int): BpCategory = when {
    systolic >= 180 || diastolic >= 120 -> BpCategory.CRISIS
    systolic >= 140 || diastolic >= 90 -> BpCategory.STAGE2
    systolic >= 130 || diastolic >= 80 -> BpCategory.STAGE1
    systolic >= 120 -> BpCategory.ELEVATED
    else -> BpCategory.NORMAL
}

@Composable
private fun categoryLabel(category: BpCategory): String = when (category) {
    BpCategory.NORMAL -> stringResource(R.string.category_normal)
    BpCategory.ELEVATED -> stringResource(R.string.category_elevated)
    BpCategory.STAGE1 -> stringResource(R.string.category_stage1)
    BpCategory.STAGE2 -> stringResource(R.string.category_stage2)
    BpCategory.CRISIS -> stringResource(R.string.category_crisis)
}

@Composable
fun ReadingItem(reading: BpReading, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth().clickable { onClick() }) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                val valueText = stringResource(R.string.reading_value_format, reading.systolic, reading.diastolic) +
                    (reading.pulse?.let { stringResource(R.string.reading_pulse_suffix, it) } ?: "")
                Text(text = valueText, style = MaterialTheme.typography.titleMedium)
                Text(text = DateUtils.formatDisplay(reading.timestamp), style = MaterialTheme.typography.bodySmall)
                if (!reading.note.isNullOrBlank()) {
                    Text(text = reading.note, style = MaterialTheme.typography.bodySmall)
                }
            }
            Text(
                text = categoryLabel(categoryFor(reading.systolic, reading.diastolic)),
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}
