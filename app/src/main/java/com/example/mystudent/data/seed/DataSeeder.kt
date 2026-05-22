package com.example.mystudent.data.seed

import android.content.Context
import android.content.SharedPreferences
import com.example.mystudent.data.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DataSeeder(context: Context, private val database: AppDatabase) {

    private val prefs: SharedPreferences = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    suspend fun seedIfNeeded() = withContext(Dispatchers.IO) {
        if (!prefs.getBoolean(KEY_SEEDED, false)) {
            val students = SeedData.generateStudents()
            val listings = SeedData.generateListings()

            database.studentDao().apply {
                students.forEach { insert(it) }
            }
            database.listingDao().apply {
                listings.forEach { insert(it) }
            }

            prefs.edit().putBoolean(KEY_SEEDED, true).apply()
        }
    }

    companion object {
        private const val KEY_SEEDED = "data_seeded"
    }
}
