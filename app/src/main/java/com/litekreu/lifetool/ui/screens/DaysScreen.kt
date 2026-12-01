package com.litekreu.lifetool.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.litekreu.lifetool.R
import com.litekreu.lifetool.helpers.getCurrentWeekDays
import com.litekreu.lifetool.navigation.Routes
import com.litekreu.lifetool.ui.components.days.DayItem

@Composable
fun DaysScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
) {
    val weekDays = remember { getCurrentWeekDays() }

    Scaffold(
        topBar = {
            Text(
                text = stringResource(R.string.days_title),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Medium
            )
        },
        modifier = modifier.padding(horizontal = 18.dp),
    ) { padding ->
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainer,
            modifier = Modifier.fillMaxSize(),
        ) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(
                    padding.plus(other = PaddingValues(top = 12.dp))
                )
            ) {
                items(weekDays) { weekDay ->
                    DayItem(
                        day = weekDay,
                        onClick = { navController.navigate(Routes.DayTasks) }
                    )
                }
            }
        }
    }
}