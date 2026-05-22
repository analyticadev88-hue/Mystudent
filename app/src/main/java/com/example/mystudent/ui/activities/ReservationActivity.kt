package com.example.mystudent.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.mystudent.data.entities.Listing
import com.example.mystudent.databinding.ActivityReservationBinding
import com.example.mystudent.utils.DateUtils
import com.example.mystudent.utils.PreferenceManager
import com.example.mystudent.viewmodel.ListingViewModel
import com.example.mystudent.R
import com.example.mystudent.viewmodel.ReservationViewModel

class ReservationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReservationBinding
    private lateinit var listingViewModel: ListingViewModel
    private lateinit var reservationViewModel: ReservationViewModel
    private lateinit var prefs: PreferenceManager
    private var listing: Listing? = null
    private var step = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReservationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        listingViewModel = ViewModelProvider(this)[ListingViewModel::class.java]
        reservationViewModel = ViewModelProvider(this)[ReservationViewModel::class.java]
        prefs = PreferenceManager(this)

        val viewMode = intent.getBooleanExtra("view_mode", false)
        val reservationId = intent.getIntExtra("reservation_id", -1)

        if (viewMode && reservationId != -1) {
            showReceiptView(reservationId)
            return
        }

        val listingId = intent.getIntExtra("listing_id", -1)
        if (listingId == -1) {
            finish()
            return
        }

        listingViewModel.getById(listingId)
        listingViewModel.searchResults.observe(this) { listings ->
            listings.firstOrNull()?.let {
                listing = it
                populateReview(it)
            }
        }

        binding.btnProceed.setOnClickListener { goToStep2() }
        binding.btnPay.setOnClickListener { processPayment() }
        binding.btnDownloadReceipt.setOnClickListener {
            Toast.makeText(this, "Receipt downloaded", Toast.LENGTH_SHORT).show()
        }
        binding.btnViewReservations.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        binding.btnBackHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        binding.rgPayment.setOnCheckedChangeListener { _, checkedId ->
            binding.layoutCardDetails.visibility = if (checkedId == R.id.rbCard) View.VISIBLE else View.GONE
        }

        reservationViewModel.operationResult.observe(this) { success ->
            if (success) {
                showStep3()
            } else {
                Toast.makeText(this, "Reservation failed. Listing may be taken.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun populateReview(l: Listing) {
        binding.tvListingTitle.text = l.title
        binding.tvListingPrice.text = "BWP ${l.price.toInt()}/month"
        Glide.with(this).load(l.imageUrl).placeholder(android.R.drawable.ic_menu_gallery).into(binding.ivListingImage)
        binding.tvRent.text = "BWP ${l.price.toInt()}"
        binding.tvDeposit.text = "BWP ${l.depositAmount.toInt()}"
        binding.tvTotal.text = "BWP ${(l.price + l.depositAmount).toInt()}"
    }

    private fun goToStep2() {
        step = 2
        binding.layoutStep1.visibility = View.GONE
        binding.layoutStep2.visibility = View.VISIBLE
        binding.layoutStep3.visibility = View.GONE
    }

    private fun processPayment() {
        val selectedId = binding.rgPayment.checkedRadioButtonId
        if (selectedId == -1) {
            Toast.makeText(this, "Select a payment method", Toast.LENGTH_SHORT).show()
            return
        }

        val method = when (selectedId) {
            R.id.rbOrangeMoney -> "Orange Money"
            R.id.rbMyZaka -> "MyZaka"
            R.id.rbBankTransfer -> "Bank Transfer"
            R.id.rbCard -> {
                val cardNumber = binding.etCardNumber.text.toString().trim()
                val expiry = binding.etCardExpiry.text.toString().trim()
                val cvv = binding.etCardCvv.text.toString().trim()
                if (cardNumber.isEmpty() || expiry.isEmpty() || cvv.isEmpty()) {
                    Toast.makeText(this, "Enter all card details", Toast.LENGTH_SHORT).show()
                    return
                }
                if (binding.cbSaveCard.isChecked) {
                    prefs.savePreferences("saved_card:$cardNumber")
                }
                "Credit / Debit Card"
            }
            else -> "Unknown"
        }

        listing?.let {
            prefs.getStudentId()?.let { studentId ->
                reservationViewModel.createReservation(studentId, it, method)
            }
        }
    }

    private fun showStep3() {
        step = 3
        binding.layoutStep1.visibility = View.GONE
        binding.layoutStep2.visibility = View.GONE
        binding.layoutStep3.visibility = View.VISIBLE

        val ref = "RES-${System.currentTimeMillis()}"
        binding.tvRefNumber.text = ref
        binding.tvDateTime.text = DateUtils.formatDateTime(System.currentTimeMillis())
        binding.tvStudentName.text = prefs.getFullName()
        binding.tvStudentId.text = prefs.getStudentId()
        listing?.let {
            binding.tvListingDetails.text = "${it.title} - ${it.location}"
            binding.tvAmountPaid.text = "BWP ${(it.price + it.depositAmount).toInt()}"
        }
        val selectedId = binding.rgPayment.checkedRadioButtonId
        val method = when (selectedId) {
            R.id.rbOrangeMoney -> "Orange Money"
            R.id.rbMyZaka -> "MyZaka"
            R.id.rbBankTransfer -> "Bank Transfer"
            R.id.rbCard -> "Credit / Debit Card"
            else -> ""
        }
        binding.tvPaymentMethod.text = method
    }

    private fun showReceiptView(reservationId: Int) {
        binding.layoutStep1.visibility = View.GONE
        binding.layoutStep2.visibility = View.GONE
        binding.layoutStep3.visibility = View.VISIBLE
        binding.tvRefNumber.text = "RES-2024-$reservationId"
    }
}
