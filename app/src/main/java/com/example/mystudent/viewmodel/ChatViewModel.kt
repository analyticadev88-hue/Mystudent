package com.example.mystudent.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.mystudent.data.AppDatabase
import com.example.mystudent.data.entities.ChatMessage
import com.example.mystudent.data.repository.ChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ChatViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ChatRepository

    private val _messages = MutableLiveData<List<ChatMessage>>()
    val messages: LiveData<List<ChatMessage>> = _messages

    init {
        val dao = AppDatabase.getDatabase(application).chatDao()
        repository = ChatRepository(dao)
    }

    fun loadConversation(listingId: Int, user1: String, user2: String) = viewModelScope.launch {
        repository.getConversation(listingId, user1, user2).collect {
            _messages.postValue(it)
        }
    }

    fun sendMessage(message: ChatMessage) = viewModelScope.launch {
        repository.insert(message)
    }

    fun markAsRead(senderId: String, receiverId: String) = viewModelScope.launch {
        repository.markAsRead(senderId, receiverId)
    }

    fun getUnreadCount(userId: String): Flow<Int> = repository.getUnreadCount(userId)
}
