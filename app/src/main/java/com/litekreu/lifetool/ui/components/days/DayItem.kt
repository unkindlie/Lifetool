package com.litekreu.lifetool.ui.components.days

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.litekreu.lifetool.helpers.localization.getLocalizedMonths
import com.litekreu.lifetool.helpers.localization.getLocalizedWeekDays
import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate

@Composable
fun DayItem(
    modifier: Modifier = Modifier,
    day: LocalDate,
    onClick: () -> Unit = {}
) {
    val isWeekendDay = listOf(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY).contains(day.dayOfWeek)

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = if (isWeekendDay)
            MaterialTheme.colorScheme.surfaceContainer
            else MaterialTheme.colorScheme.primaryContainer,
        shape = RoundedCornerShape(12.dp),
        border = if (isWeekendDay) BorderStroke(
            color = MaterialTheme.colorScheme.primaryContainer,
            width = 3.dp,
        ) else null,
        onClick = onClick
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier.padding(14.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = getLocalizedWeekDays(day.dayOfWeek),
                    fontWeight = FontWeight.Medium,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(text = "${getLocalizedMonths(day.month)}, ${day.day} ")
            }
            Text(
                text = "0\\0",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Medium
            )
        }
    }
}