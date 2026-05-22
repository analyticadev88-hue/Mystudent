package com.example.mystudent.data.dao

import androidx.room.*
import com.example.mystudent.data.entities.Student
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(student: Student): Long

    @Update
    suspend fun update(student: Student)

    @Delete
    suspend fun delete(student: Student)

    @Query("SELECT * FROM students WHERE id = :id")
    suspend fun getById(id: Int): Student?

    @Query("SELECT * FROM students WHERE email = :email LIMIT 1")
    suspend fun getByEmail(email: String): Student?

    @Query("SELECT * FROM students WHERE studentId = :studentId LIMIT 1")
    suspend fun getByStudentId(studentId: String): Student?

    @Query("SELECT * FROM students ORDER BY createdAt DESC")
    fun getAll(): Flow<List<Student>>

    @Query("SELECT * FROM students WHERE role = :role")
    fun getByRole(role: String): Flow<List<Student>>

    @Query("SELECT COUNT(*) FROM students")
    suspend fun count(): Int
}
