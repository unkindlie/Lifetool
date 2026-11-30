package com.litekreu.lifetool.data

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RoomDatabase
import com.litekreu.lifetool.data.dao.SavedMessageDao
import com.litekreu.lifetool.data.dao.TaskDao
import com.litekreu.lifetool.data.entities.SavedMessageEntity
import com.litekreu.lifetool.data.entities.TaskEntity

@Database(
    entities = [
        TaskEntity::class,
        SavedMessageEntity::class
    ],
    version = 3,
    autoMigrations = [
        AutoMigration(2, 3)
    ],
    exportSchema = true
)
abstract class LifetoolDatabase: RoomDatabase() {
    abstract val taskDao: TaskDao
    abstract val savedMessageDao: SavedMessageDao
}