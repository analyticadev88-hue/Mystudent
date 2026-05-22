package com.example.mystudent.data.dao

import androidx.room.*
import com.example.mystudent.data.entities.Reservation
import kotlinx.coroutines.flow.Flow

@Dao
interface ReservationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(reservation: Reservation): Long

    @Update
    suspend fun update(reservation: Reservation)

    @Delete
    suspend fun delete(reservation: Reservation)

    @Query("SELECT * FROM reservations WHERE id = :id")
    suspend fun getById(id: Int): Reservation?

    @Query("SELECT * FROM reservations WHERE studentId = :studentId ORDER BY reservedAt DESC")
    fun getByStudent(studentId: String): Flow<List<Reservation>>

    @Query("SELECT * FROM reservations WHERE listingId = :listingId")
    fun getByListing(listingId: Int): Flow<List<Reservation>>

    @Query("SELECT * FROM reservations WHERE referenceNumber = :ref LIMIT 1")
    suspend fun getByReference(ref: String): Reservation?

    @Query("SELECT * FROM reservations ORDER BY reservedAt DESC")
    fun getAll(): Flow<List<Reservation>>

    @Query("SELECT COUNT(*) FROM reservations WHERE studentId = :studentId")
    suspend fun countByStudent(studentId: String): Int
}
