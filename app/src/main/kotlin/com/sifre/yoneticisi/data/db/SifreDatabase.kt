package com.sifre.yoneticisi.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.sifre.yoneticisi.data.dao.PasswordDao
import com.sifre.yoneticisi.data.model.PasswordEntry

@Database(entities = [PasswordEntry::class], version = 2, exportSchema = false)
abstract class SifreDatabase : RoomDatabase() {
    abstract fun passwordDao(): PasswordDao

    companion object {
        @Volatile
        private var INSTANCE: SifreDatabase? = null

        fun getDatabase(context: Context): SifreDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SifreDatabase::class.java,
                    "sifre_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
