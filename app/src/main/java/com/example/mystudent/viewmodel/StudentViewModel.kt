package com.example.mystudent.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.mystudent.data.AppDatabase
import com.example.mystudent.data.entities.Student
import com.example.mystudent.data.repository.StudentRepository
import com.example.mystudent.utils.PreferenceManager
import com.example.mystudent.utils.ValidationUtils
import kotlinx.coroutines.launch

class StudentViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: StudentRepository
    private val prefs = PreferenceManager(application)
    val allStudents: LiveData<List<Student>>

    private val _loginResult = MutableLiveData<Student?>()
    val loginResult: LiveData<Student?> = _loginResult

    private val _registerResult = MutableLiveData<Boolean>()
    val registerResult: LiveData<Boolean> = _registerResult

    init {
        val dao = AppDatabase.getDatabase(application).studentDao()
        repository = StudentRepository(dao)
        allStudents = repository.getAll().asLiveData()
    }

    fun login(email: String, password: String) = viewModelScope.launch {
        val student = repository.getByEmail(email)
        if (student != null && student.password == ValidationUtils.hashPassword(password)) {
            prefs.setLoggedIn(student.studentId, student.email, student.role, student.firstName, student.lastName)
            _loginResult.postValue(student)
        } else {
            _loginResult.postValue(null)
        }
    }

    fun register(student: Student) = viewModelScope.launch {
        val existing = repository.getByEmail(student.email)
        if (existing == null) {
            repository.insert(student.copy(password = ValidationUtils.hashPassword(student.password)))
            _registerResult.postValue(true)
        } else {
            _registerResult.postValue(false)
        }
    }

    fun getCurrentStudent() = viewModelScope.launch {
        val studentId = prefs.getStudentId()
        if (studentId != null) {
            _loginResult.postValue(repository.getByStudentId(studentId))
        }
    }

    fun logout() {
        prefs.clear()
        _loginResult.postValue(null)
    }

    fun updateStudent(student: Student) = viewModelScope.launch {
        repository.update(student)
    }
}
