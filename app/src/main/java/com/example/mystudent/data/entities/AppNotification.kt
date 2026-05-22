package com.example.mystudent.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notifications")
data class AppNotification(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val message: String,
    val type: String,
    val listingId: Int? = null,
    val isRead: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
