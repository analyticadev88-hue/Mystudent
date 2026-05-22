package com.example.mystudent.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.mystudent.data.AppDatabase
import com.example.mystudent.data.entities.Listing
import com.example.mystudent.data.repository.ListingRepository
import kotlinx.coroutines.launch

class ListingViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ListingRepository
    val allListings: LiveData<List<Listing>>
    val availableListings: LiveData<List<Listing>>

    private val _searchResults = MutableLiveData<List<Listing>>()
    val searchResults: LiveData<List<Listing>> = _searchResults

    init {
        val dao = AppDatabase.getDatabase(application).listingDao()
        repository = ListingRepository(dao)
        allListings = repository.getAll().asLiveData()
        availableListings = repository.getAvailable().asLiveData()
    }

    fun getById(id: Int) = viewModelScope.launch {
        _searchResults.postValue(listOfNotNull(repository.getById(id)))
    }

    fun search(query: String) = viewModelScope.launch {
        repository.search(query).collect {
            _searchResults.postValue(it)
        }
    }

    fun filter(location: String?, type: String?, minPrice: Double?, maxPrice: Double?, amenity: String?) = viewModelScope.launch {
        repository.getAll().collect { listings ->
            var result = listings
            if (!location.isNullOrBlank()) result = result.filter { it.location == location }
            if (!type.isNullOrBlank()) result = result.filter { it.type == type }
            if (minPrice != null) result = result.filter { it.price >= minPrice }
            if (maxPrice != null) result = result.filter { it.price <= maxPrice }
            if (!amenity.isNullOrBlank()) result = result.filter { it.amenities.contains(amenity) }
            _searchResults.postValue(result)
        }
    }

    fun updateListing(listing: Listing) = viewModelScope.launch {
        repository.update(listing)
    }
}
