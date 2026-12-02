package com.litekreu.lifetool.data

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.litekreu.lifetool.data.converters.DateConverter
import com.litekreu.lifetool.data.dao.SavedMessageDao
import com.litekreu.lifetool.data.dao.TaskDao
import com.litekreu.lifetool.data.entities.SavedMessageEntity
import com.litekreu.lifetool.data.entities.TaskEntity

@TypeConverters(DateConverter::class)
@Database(
    entities = [
        TaskEntity::class,
        SavedMessageEntity::class
    ],
    version = 4,
    autoMigrations = [
        AutoMigration(2, 3),
        AutoMigration(3, 4)
    ],
    exportSchema = true
)
abstract class LifetoolDatabase: RoomDatabase() {
    abstract val taskDao: TaskDao
    abstract val savedMessageDao: SavedMessageDao
}