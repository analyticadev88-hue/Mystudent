package com.example.mystudent

import android.app.Application
import com.example.mystudent.data.AppDatabase
import com.example.mystudent.data.seed.DataSeeder
import com.example.mystudent.utils.NotificationHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class StudentAccommodationApp : Application() {

    override fun onCreate() {
        super.onCreate()
        NotificationHelper.createNotificationChannel(this)
        CoroutineScope(Dispatchers.IO).launch {
            DataSeeder(this@StudentAccommodationApp, AppDatabase.getDatabase(this@StudentAccommodationApp)).seedIfNeeded()
        }
    }
}
