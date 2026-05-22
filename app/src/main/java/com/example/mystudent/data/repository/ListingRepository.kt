package com.example.mystudent.data.repository

import com.example.mystudent.data.dao.ListingDao
import com.example.mystudent.data.entities.Listing
import kotlinx.coroutines.flow.Flow

class ListingRepository(private val dao: ListingDao) {
    suspend fun insert(listing: Listing) = dao.insert(listing)
    suspend fun update(listing: Listing) = dao.update(listing)
    suspend fun delete(listing: Listing) = dao.delete(listing)
    suspend fun getById(id: Int) = dao.getById(id)
    fun getAll(): Flow<List<Listing>> = dao.getAll()
    fun getAvailable(): Flow<List<Listing>> = dao.getAvailable()
    fun getByLocation(location: String): Flow<List<Listing>> = dao.getByLocation(location)
    fun getByType(type: String): Flow<List<Listing>> = dao.getByType(type)
    fun getByPriceRange(min: Double, max: Double): Flow<List<Listing>> = dao.getByPriceRange(min, max)
    fun getByAmenity(amenity: String): Flow<List<Listing>> = dao.getByAmenity(amenity)
    fun search(query: String): Flow<List<Listing>> = dao.search(query)
    fun getByStatus(status: String): Flow<List<Listing>> = dao.getByStatus(status)
    fun getReservedByStudent(studentId: String): Flow<List<Listing>> = dao.getReservedByStudent(studentId)
    suspend fun count(): Int = dao.count()
}
