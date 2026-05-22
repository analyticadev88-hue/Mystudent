package com.example.mystudent.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.mystudent.data.entities.Listing
import com.example.mystudent.databinding.ActivityListingDetailBinding
import com.example.mystudent.utils.PreferenceManager
import com.example.mystudent.viewmodel.ListingViewModel

class ListingDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityListingDetailBinding
    private lateinit var viewModel: ListingViewModel
    private lateinit var prefs: PreferenceManager
    private var listing: Listing? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListingDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[ListingViewModel::class.java]
        prefs = PreferenceManager(this)

        val listingId = intent.getIntExtra("listing_id", -1)
        if (listingId == -1) {
            finish()
            return
        }

        binding.btnBack.setOnClickListener { finish() }
        binding.btnShare.setOnClickListener {
            Toast.makeText(this, "Share feature coming soon", Toast.LENGTH_SHORT).show()
        }

        binding.btnContact.setOnClickListener {
            val intent = Intent(this, ChatActivity::class.java)
            intent.putExtra("listing_id", listingId)
            intent.putExtra("landlord_name", listing?.landlordName)
            startActivity(intent)
        }

        binding.btnReserve.setOnClickListener {
            listing?.let {
                if (it.status == "available") {
                    val intent = Intent(this, ReservationActivity::class.java)
                    intent.putExtra("listing_id", it.id)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "This listing is already reserved", Toast.LENGTH_SHORT).show()
                }
            }
        }

        viewModel.getById(listingId)
        viewModel.searchResults.observe(this) { listings ->
            listings.firstOrNull()?.let { populate(it) }
        }
    }

    private fun populate(l: Listing) {
        listing = l
        binding.tvTitle.text = l.title
        binding.tvPrice.text = "BWP ${l.price.toInt()}/month"
        binding.tvLocation.text = l.location
        binding.tvType.text = l.type
        binding.tvStatus.text = l.status.uppercase()
        binding.tvDescription.text = l.description
        binding.tvLandlordName.text = l.landlordName
        binding.tvLandlordPhone.text = l.landlordPhone
        binding.tvLandlordEmail.text = l.landlordEmail
        binding.tvDeposit.text = "BWP ${l.depositAmount.toInt()}"
        binding.tvDistance.text = "${l.distanceToCampus ?: 0.0} km from campus"

        val amenities = l.amenities.split(",").filter { it.isNotBlank() }
        binding.chipGroupAmenities.removeAllViews()
        amenities.forEach { amenity ->
            val chip = com.google.android.material.chip.Chip(this)
            chip.text = amenity.trim()
            chip.isClickable = false
            binding.chipGroupAmenities.addView(chip)
        }

        if (l.status != "available") {
            binding.btnReserve.isEnabled = false
            binding.btnReserve.text = "RESERVED"
        }

        Glide.with(this).load(l.imageUrl).placeholder(android.R.drawable.ic_menu_gallery).into(binding.ivHeader)
    }
}
