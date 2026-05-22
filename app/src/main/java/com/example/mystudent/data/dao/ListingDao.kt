package com.example.mystudent.data.dao

import androidx.room.*
import com.example.mystudent.data.entities.Listing
import kotlinx.coroutines.flow.Flow

@Dao
interface ListingDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(listing: Listing): Long

    @Update
    suspend fun update(listing: Listing)

    @Delete
    suspend fun delete(listing: Listing)

    @Query("SELECT * FROM listings WHERE id = :id")
    suspend fun getById(id: Int): Listing?

    @Query("SELECT * FROM listings ORDER BY createdAt DESC")
    fun getAll(): Flow<List<Listing>>

    @Query("SELECT * FROM listings WHERE status = 'available' ORDER BY createdAt DESC")
    fun getAvailable(): Flow<List<Listing>>

    @Query("SELECT * FROM listings WHERE location = :location")
    fun getByLocation(location: String): Flow<List<Listing>>

    @Query("SELECT * FROM listings WHERE type = :type")
    fun getByType(type: String): Flow<List<Listing>>

    @Query("SELECT * FROM listings WHERE price BETWEEN :minPrice AND :maxPrice")
    fun getByPriceRange(minPrice: Double, maxPrice: Double): Flow<List<Listing>>

    @Query("SELECT * FROM listings WHERE amenities LIKE '%' || :amenity || '%'")
    fun getByAmenity(amenity: String): Flow<List<Listing>>

    @Query("SELECT * FROM listings WHERE title LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%' OR location LIKE '%' || :query || '%'")
    fun search(query: String): Flow<List<Listing>>

    @Query("SELECT * FROM listings WHERE status = :status")
    fun getByStatus(status: String): Flow<List<Listing>>

    @Query("SELECT * FROM listings WHERE reservedByStudentId = :studentId")
    fun getReservedByStudent(studentId: String): Flow<List<Listing>>

    @Query("SELECT COUNT(*) FROM listings")
    suspend fun count(): Int
}
