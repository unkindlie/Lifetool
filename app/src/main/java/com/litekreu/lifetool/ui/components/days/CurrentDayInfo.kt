package com.litekreu.lifetool.ui.components.days

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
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
import kotlinx.datetime.LocalDate

@Composable
fun CurrentDayInfo(
    modifier: Modifier = Modifier,
    date: LocalDate
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(3.dp, color = MaterialTheme.colorScheme.tertiaryContainer),
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Current day:",
                    style = MaterialTheme.typography.titleLarge
                )
                Icon(imageVector = Icons.Filled.Info, contentDescription = "Current day information")
            }
            Text(
                text = "${getLocalizedWeekDays(date.dayOfWeek)}, " +
                        "${getLocalizedMonths(date.month)}, ${date.day}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Medium
            )
        }
    }
}