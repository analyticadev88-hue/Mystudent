package com.example.mystudent.data.repository

import com.example.mystudent.data.dao.ChatDao
import com.example.mystudent.data.entities.ChatMessage
import kotlinx.coroutines.flow.Flow

class ChatRepository(private val dao: ChatDao) {
    suspend fun insert(message: ChatMessage) = dao.insert(message)
    suspend fun update(message: ChatMessage) = dao.update(message)
    suspend fun delete(message: ChatMessage) = dao.delete(message)
    fun getConversation(listingId: Int, user1: String, user2: String): Flow<List<ChatMessage>> =
        dao.getConversation(listingId, user1, user2)
    fun getMessagesForUser(userId: String): Flow<List<ChatMessage>> = dao.getMessagesForUser(userId)
    suspend fun markAsRead(senderId: String, receiverId: String) = dao.markAsRead(senderId, receiverId)
    fun getUnreadCount(userId: String): Flow<Int> = dao.getUnreadCount(userId)
    fun getUnreadMessages(userId: String): Flow<List<ChatMessage>> = dao.getUnreadMessages(userId)
}
