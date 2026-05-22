package com.example.mystudent.data.repository

import com.example.mystudent.data.dao.NotificationDao
import com.example.mystudent.data.entities.AppNotification
import kotlinx.coroutines.flow.Flow

class NotificationRepository(private val dao: NotificationDao) {
    suspend fun insert(notification: AppNotification) = dao.insert(notification)
    suspend fun update(notification: AppNotification) = dao.update(notification)
    suspend fun delete(notification: AppNotification) = dao.delete(notification)
    fun getAll(): Flow<List<AppNotification>> = dao.getAll()
    fun getUnread(): Flow<List<AppNotification>> = dao.getUnread()
    fun getUnreadCount(): Flow<Int> = dao.getUnreadCount()
    suspend fun markAsRead(id: Int) = dao.markAsRead(id)
    suspend fun markAllAsRead() = dao.markAllAsRead()
    suspend fun clearAll() = dao.clearAll()
}
