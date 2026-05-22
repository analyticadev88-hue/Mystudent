package com.example.mystudent.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.mystudent.data.AppDatabase
import com.example.mystudent.data.entities.Listing
import com.example.mystudent.data.entities.Reservation
import com.example.mystudent.data.repository.ListingRepository
import com.example.mystudent.data.repository.ReservationRepository
import com.example.mystudent.utils.DateUtils
import kotlinx.coroutines.launch

class ReservationViewModel(application: Application) : AndroidViewModel(application) {
    private val reservationRepo: ReservationRepository
    private val listingRepo: ListingRepository

    private val _reservations = MutableLiveData<List<Reservation>>()
    val reservations: LiveData<List<Reservation>> = _reservations

    private val _operationResult = MutableLiveData<Boolean>()
    val operationResult: LiveData<Boolean> = _operationResult

    init {
        val db = AppDatabase.getDatabase(application)
        reservationRepo = ReservationRepository(db.reservationDao())
        listingRepo = ListingRepository(db.listingDao())
    }

    fun loadReservations(studentId: String) = viewModelScope.launch {
        reservationRepo.getByStudent(studentId).collect {
            _reservations.postValue(it)
        }
    }

    fun createReservation(studentId: String, listing: Listing, paymentMethod: String) = viewModelScope.launch {
        if (listing.status != "available") {
            _operationResult.postValue(false)
            return@launch
        }
        val ref = "RES-${System.currentTimeMillis()}"
        val reservation = Reservation(
            referenceNumber = ref,
            studentId = studentId,
            listingId = listing.id,
            amount = listing.price + listing.depositAmount,
            paymentMethod = paymentMethod,
            paymentStatus = "paid",
            receiptNumber = "RCP-${System.currentTimeMillis()}",
            expiresAt = DateUtils.addHours(48)
        )
        reservationRepo.insert(reservation)
        listingRepo.update(listing.copy(status = "reserved", reservedByStudentId = studentId, reservedAt = System.currentTimeMillis()))
        _operationResult.postValue(true)
    }

    fun getById(id: Int) = viewModelScope.launch {
        reservationRepo.getById(id)?.let {
            _reservations.postValue(listOf(it))
        }
    }
}
