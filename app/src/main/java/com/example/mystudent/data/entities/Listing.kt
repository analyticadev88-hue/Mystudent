package com.example.mystudent.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "listings")
data class Listing(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val price: Double,
    val depositAmount: Double,
    val location: String,
    val type: String,
    val amenities: String,
    val availabilityDate: Long,
    val imageUrl: String,
    val landlordName: String,
    val landlordPhone: String,
    val landlordEmail: String,
    val status: String = "available",
    val reservedByStudentId: String? = null,
    val reservedAt: Long? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val distanceToCampus: Double? = null,
    val createdAt: Long = System.currentTimeMillis()
)
