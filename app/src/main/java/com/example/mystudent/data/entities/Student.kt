package com.example.mystudent.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "students")
data class Student(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val studentId: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val password: String,
    val phone: String,
    val program: String,
    val yearOfStudy: Int,
    val preferences: String? = null,
    val role: String = "student",
    val createdAt: Long = System.currentTimeMillis()
)
