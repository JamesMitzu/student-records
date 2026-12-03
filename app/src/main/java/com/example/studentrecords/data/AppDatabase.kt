package com.example.studentrecords.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Student::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java, "student-db"
                ).fallbackToDestructiveMigration()
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            CoroutineScope(Dispatchers.IO).launch {
                                val dao = getDatabase(context).studentDao()
                                val samples = listOf(
                                    Student(fullName = "Juan Dela Cruz", course = "BSIT", yearLevel = 3),
                                    Student(fullName = "Maria Santos", course = "BSIT", yearLevel = 2),
                                    Student(fullName = "Jose Rizal", course = "BSCS", yearLevel = 1),
                                    Student(fullName = "Ana Reyes", course = "BSIT", yearLevel = 4),
                                    Student(fullName = "Pedro Penduko", course = "BSCS", yearLevel = 3)
                                )
                                samples.forEach { dao.insertStudent(it) }
                            }
                        }
                    }).build()
                INSTANCE = instance
                instance
            }
        }
    }
}