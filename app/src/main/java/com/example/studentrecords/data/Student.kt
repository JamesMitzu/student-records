package com.example.studentrecords.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "students")
data class Student(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fullName: String,
    val course: String,
    val yearLevel: Int,
    val createdAt: Long = System.currentTimeMillis()
)