package com.example.mystudent.data.dao

import androidx.room.*
import com.example.mystudent.data.entities.ChatMessage
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(message: ChatMessage): Long

    @Update
    suspend fun update(message: ChatMessage)

    @Delete
    suspend fun delete(message: ChatMessage)

    @Query("SELECT * FROM chat_messages WHERE listingId = :listingId AND ((senderId = :user1 AND receiverId = :user2) OR (senderId = :user2 AND receiverId = :user1)) ORDER BY timestamp ASC")
    fun getConversation(listingId: Int, user1: String, user2: String): Flow<List<ChatMessage>>

    @Query("SELECT * FROM chat_messages WHERE senderId = :userId OR receiverId = :userId ORDER BY timestamp DESC")
    fun getMessagesForUser(userId: String): Flow<List<ChatMessage>>

    @Query("UPDATE chat_messages SET isRead = 1 WHERE senderId = :senderId AND receiverId = :receiverId AND isRead = 0")
    suspend fun markAsRead(senderId: String, receiverId: String)

    @Query("SELECT COUNT(*) FROM chat_messages WHERE receiverId = :userId AND isRead = 0")
    fun getUnreadCount(userId: String): Flow<Int>

    @Query("SELECT * FROM chat_messages WHERE receiverId = :userId AND isRead = 0 ORDER BY timestamp DESC")
    fun getUnreadMessages(userId: String): Flow<List<ChatMessage>>
}
