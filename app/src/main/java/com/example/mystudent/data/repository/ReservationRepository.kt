package com.example.mystudent.data.repository

import com.example.mystudent.data.dao.ReservationDao
import com.example.mystudent.data.entities.Reservation
import kotlinx.coroutines.flow.Flow

class ReservationRepository(private val dao: ReservationDao) {
    suspend fun insert(reservation: Reservation) = dao.insert(reservation)
    suspend fun update(reservation: Reservation) = dao.update(reservation)
    suspend fun delete(reservation: Reservation) = dao.delete(reservation)
    suspend fun getById(id: Int) = dao.getById(id)
    fun getByStudent(studentId: String): Flow<List<Reservation>> = dao.getByStudent(studentId)
    fun getByListing(listingId: Int): Flow<List<Reservation>> = dao.getByListing(listingId)
    suspend fun getByReference(ref: String) = dao.getByReference(ref)
    fun getAll(): Flow<List<Reservation>> = dao.getAll()
    suspend fun countByStudent(studentId: String): Int = dao.countByStudent(studentId)
}
