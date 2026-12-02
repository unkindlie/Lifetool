package com.litekreu.lifetool.data.converters

import androidx.room.TypeConverter
import kotlinx.datetime.LocalDate

class DateConverter {
    @TypeConverter
    fun fromLocalDate(date: LocalDate): String = date.toString()

    @TypeConverter
    fun toLocalDate(value: String): LocalDate = LocalDate.parse(value)
}