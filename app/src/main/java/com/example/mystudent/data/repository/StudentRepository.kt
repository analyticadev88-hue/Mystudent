package com.example.mystudent.data.repository

import com.example.mystudent.data.dao.StudentDao
import com.example.mystudent.data.entities.Student
import kotlinx.coroutines.flow.Flow

class StudentRepository(private val dao: StudentDao) {
    suspend fun insert(student: Student) = dao.insert(student)
    suspend fun update(student: Student) = dao.update(student)
    suspend fun delete(student: Student) = dao.delete(student)
    suspend fun getById(id: Int) = dao.getById(id)
    suspend fun getByEmail(email: String) = dao.getByEmail(email)
    suspend fun getByStudentId(studentId: String) = dao.getByStudentId(studentId)
    fun getAll(): Flow<List<Student>> = dao.getAll()
    fun getByRole(role: String): Flow<List<Student>> = dao.getByRole(role)
    suspend fun count(): Int = dao.count()
}
