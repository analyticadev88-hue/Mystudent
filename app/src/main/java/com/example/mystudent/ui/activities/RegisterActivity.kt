package com.example.mystudent.ui.activities

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.mystudent.data.entities.Student
import com.example.mystudent.databinding.ActivityRegisterBinding
import com.example.mystudent.utils.ValidationUtils
import com.example.mystudent.viewmodel.StudentViewModel

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var viewModel: StudentViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[StudentViewModel::class.java]

        val programs = listOf("BSc CS", "BSc IT", "BCom", "BBA", "Diploma IT", "BSc Software Engineering", "BSc Cyber Security", "BCom Finance", "BSc Data Science", "BSc Networking")
        binding.spinnerProgram.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, programs)

        val years = listOf("1", "2", "3", "4")
        binding.spinnerYear.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, years)

        val roles = listOf("Student", "Provider")
        binding.spinnerRole.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, roles)

        binding.spinnerRole.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                val isStudent = roles[position] == "Student"
                binding.layoutStudentFields.visibility = if (isStudent) View.VISIBLE else View.GONE
                binding.layoutStudentFields2.visibility = if (isStudent) View.VISIBLE else View.GONE
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        binding.btnRegister.setOnClickListener { attemptRegister() }
        binding.tvLogin.setOnClickListener { finish() }

        viewModel.registerResult.observe(this) { success ->
            if (success) {
                Toast.makeText(this, "Registration successful! Please login.", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Email already registered", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun attemptRegister() {
        val studentId = binding.etStudentId.text.toString().trim()
        val firstName = binding.etFirstName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val phone = binding.etPhone.text.toString().trim()
        val program = binding.spinnerProgram.selectedItem?.toString() ?: "N/A"
        val year = binding.spinnerYear.selectedItem?.toString()?.toIntOrNull() ?: 1
        val password = binding.etPassword.text.toString().trim()
        val confirm = binding.etConfirmPassword.text.toString().trim()
        val role = binding.spinnerRole.selectedItem.toString().lowercase()
        val isStudent = role == "student"

        if (isStudent && !ValidationUtils.isValidStudentId(studentId)) {
            binding.etStudentId.error = "Format: BACYYYYXXX"
            return
        }
        if (!ValidationUtils.isNotEmpty(firstName)) {
            binding.etFirstName.error = "Required"
            return
        }
        if (!ValidationUtils.isNotEmpty(lastName)) {
            binding.etLastName.error = "Required"
            return
        }
        if (!ValidationUtils.isValidEmail(email)) {
            binding.etEmail.error = "Valid email required"
            return
        }
        if (!ValidationUtils.isValidPhone(phone)) {
            binding.etPhone.error = "Format: +267 XX XXX XXX"
            return
        }
        if (!ValidationUtils.isValidPassword(password)) {
            binding.etPassword.error = "Minimum 6 characters"
            return
        }
        if (password != confirm) {
            binding.etConfirmPassword.error = "Passwords do not match"
            return
        }

        val id = if (isStudent) studentId else "PROV${System.currentTimeMillis()}"

        val student = Student(
            studentId = id,
            firstName = firstName,
            lastName = lastName,
            email = email,
            password = password,
            phone = phone,
            program = program,
            yearOfStudy = year,
            role = role
        )
        viewModel.register(student)
    }
}
