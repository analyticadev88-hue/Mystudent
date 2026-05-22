package com.example.mystudent.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reservations")
data class Reservation(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val referenceNumber: String,
    val studentId: String,
    val listingId: Int,
    val amount: Double,
    val paymentMethod: String,
    val paymentStatus: String = "pending",
    val receiptNumber: String? = null,
    val reservedAt: Long = System.currentTimeMillis(),
    val expiresAt: Long? = null
)
