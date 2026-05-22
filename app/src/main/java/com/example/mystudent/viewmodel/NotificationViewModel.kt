package com.example.mystudent.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.mystudent.data.AppDatabase
import com.example.mystudent.data.entities.AppNotification
import com.example.mystudent.data.repository.ListingRepository
import com.example.mystudent.data.repository.NotificationRepository
import kotlinx.coroutines.launch

class NotificationViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: NotificationRepository
    private val listingRepo: ListingRepository

    val allNotifications: LiveData<List<AppNotification>>
    val unreadNotifications: LiveData<List<AppNotification>>
    val unreadCount: LiveData<Int>

    init {
        val db = AppDatabase.getDatabase(application)
        repository = NotificationRepository(db.notificationDao())
        listingRepo = ListingRepository(db.listingDao())
        allNotifications = repository.getAll().asLiveData()
        unreadNotifications = repository.getUnread().asLiveData()
        unreadCount = repository.getUnreadCount().asLiveData()
    }

    fun insert(notification: AppNotification) = viewModelScope.launch {
        repository.insert(notification)
    }

    fun markAsRead(id: Int) = viewModelScope.launch {
        repository.markAsRead(id)
    }

    fun markAllAsRead() = viewModelScope.launch {
        repository.markAllAsRead()
    }

    fun checkForMatchingListings(preferences: String) = viewModelScope.launch {
        listingRepo.getAll().collect { listings ->
            val prefs = preferences.split(",").map { it.trim() }
            val matches = listings.filter { listing ->
                prefs.any { pref ->
                    listing.location.contains(pref, true) ||
                    listing.type.contains(pref, true) ||
                    listing.amenities.contains(pref, true)
                }
            }
            matches.forEach { listing ->
                insert(
                    AppNotification(
                        title = "New Match!",
                        message = "${listing.title} in ${listing.location} matches your preferences",
                        type = "match",
                        listingId = listing.id
                    )
                )
            }
        }
    }
}
