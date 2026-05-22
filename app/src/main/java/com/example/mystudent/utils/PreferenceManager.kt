package com.example.mystudent.utils

import android.content.Context
import android.content.SharedPreferences

class PreferenceManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE)

    fun setLoggedIn(studentId: String, email: String, role: String, firstName: String, lastName: String) {
        prefs.edit().apply {
            putBoolean(Constants.KEY_LOGGED_IN, true)
            putString(Constants.KEY_STUDENT_ID, studentId)
            putString(Constants.KEY_EMAIL, email)
            putString(Constants.KEY_ROLE, role)
            putString(Constants.KEY_FIRST_NAME, firstName)
            putString(Constants.KEY_LAST_NAME, lastName)
            apply()
        }
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(Constants.KEY_LOGGED_IN, false)
    fun getStudentId(): String? = prefs.getString(Constants.KEY_STUDENT_ID, null)
    fun getEmail(): String? = prefs.getString(Constants.KEY_EMAIL, null)
    fun getRole(): String? = prefs.getString(Constants.KEY_ROLE, Constants.ROLE_STUDENT)
    fun getFirstName(): String? = prefs.getString(Constants.KEY_FIRST_NAME, "")
    fun getLastName(): String? = prefs.getString(Constants.KEY_LAST_NAME, "")
    fun getFullName(): String = "${getFirstName()} ${getLastName()}".trim()

    fun clear() {
        prefs.edit().clear().apply()
    }

    fun savePreferences(preferences: String) {
        prefs.edit().putString("user_preferences", preferences).apply()
    }

    fun getPreferences(): String? = prefs.getString("user_preferences", null)
}
