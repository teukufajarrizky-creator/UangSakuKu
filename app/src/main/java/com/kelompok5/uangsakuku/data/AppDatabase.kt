```kotlin
package com.kelompok5.uangsakuku.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Belanja::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun belanjaDao(): BelanjaDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "uangsakuku.db"
                ).build().also { instance = it }
            }
    }
}
