package com.example.mystudent.ui.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.mystudent.databinding.ActivityLoginBinding
import com.example.mystudent.utils.ValidationUtils
import com.example.mystudent.viewmodel.StudentViewModel

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var viewModel: StudentViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[StudentViewModel::class.java]

        binding.btnLogin.setOnClickListener { attemptLogin() }
        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
        binding.tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Contact admin to reset password", Toast.LENGTH_SHORT).show()
        }

        viewModel.loginResult.observe(this) { student ->
            if (student != null) {
                Toast.makeText(this, "Welcome ${student.firstName}!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun attemptLogin() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (!ValidationUtils.isValidEmail(email)) {
            binding.etEmail.error = "Valid email required"
            return
        }
        if (!ValidationUtils.isValidPassword(password)) {
            binding.etPassword.error = "Minimum 6 characters"
            return
        }

        viewModel.login(email, password)
    }
}
