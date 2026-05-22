package com.example.mystudent.utils

import android.util.Patterns

object ValidationUtils {

    fun isValidEmail(email: String): Boolean {
        return email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    fun isValidPhone(phone: String): Boolean {
        val regex = Regex("^\\+267\\s?7[0-9]\\s?[0-9]{3}\\s?[0-9]{3}\$")
        return regex.matches(phone.replace("-", " "))
    }

    fun isValidStudentId(id: String): Boolean {
        val regex = Regex("^BAC[0-9]{4}[0-9]{3}\$")
        return regex.matches(id)
    }

    fun isPositiveNumber(value: String): Boolean {
        return value.toDoubleOrNull()?.let { it > 0 } ?: false
    }

    fun isNotEmpty(value: String): Boolean = value.isNotBlank()

    fun isFutureDate(timestamp: Long): Boolean = timestamp >= System.currentTimeMillis()

    fun hashPassword(password: String): String = password.hashCode().toString()
}
