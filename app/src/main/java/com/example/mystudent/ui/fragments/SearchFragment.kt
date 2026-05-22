package com.example.mystudent.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mystudent.data.seed.SeedData
import com.example.mystudent.databinding.FragmentSearchBinding
import com.example.mystudent.ui.activities.ListingDetailActivity
import com.example.mystudent.ui.adapters.ListingAdapter
import com.example.mystudent.viewmodel.ListingViewModel

class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ListingViewModel
    private var filtersExpanded = false

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[ListingViewModel::class.java]

        val adapter = ListingAdapter { listing ->
            val intent = Intent(requireContext(), ListingDetailActivity::class.java)
            intent.putExtra("listing_id", listing.id)
            startActivity(intent)
        }
        binding.recyclerResults.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerResults.adapter = adapter

        binding.spinnerLocation.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, listOf("All") + SeedData.locations)
        binding.spinnerType.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, listOf("All") + SeedData.types)
        binding.spinnerAmenity.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, listOf("All") + SeedData.amenitiesList)

        binding.layoutFilterHeader.setOnClickListener {
            filtersExpanded = !filtersExpanded
            binding.layoutFilters.visibility = if (filtersExpanded) View.VISIBLE else View.GONE
            binding.ivFilterToggle.rotation = if (filtersExpanded) 180f else 0f
        }

        binding.btnApply.setOnClickListener { applyFilters() }
        binding.btnClear.setOnClickListener {
            binding.spinnerLocation.setSelection(0)
            binding.spinnerType.setSelection(0)
            binding.etMinPrice.text?.clear()
            binding.etMaxPrice.text?.clear()
            binding.spinnerAmenity.setSelection(0)
            viewModel.availableListings.observe(viewLifecycleOwner) { listings ->
                adapter.submitList(listings)
            }
        }

        binding.etSearch.setOnEditorActionListener { _, _, _ ->
            val query = binding.etSearch.text?.toString() ?: ""
            if (query.isNotBlank()) {
                viewModel.search(query)
            }
            true
        }

        viewModel.searchResults.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        viewModel.availableListings.observe(viewLifecycleOwner) { listings ->
            if (binding.spinnerLocation.selectedItemPosition == 0 &&
                binding.spinnerType.selectedItemPosition == 0 &&
                binding.etMinPrice.text.isNullOrBlank()
            ) {
                adapter.submitList(listings)
            }
        }
    }

    private fun applyFilters() {
        val location = binding.spinnerLocation.selectedItem.toString().takeIf { it != "All" }
        val type = binding.spinnerType.selectedItem.toString().takeIf { it != "All" }
        val minPrice = binding.etMinPrice.text.toString().toDoubleOrNull()
        val maxPrice = binding.etMaxPrice.text.toString().toDoubleOrNull()
        val amenity = binding.spinnerAmenity.selectedItem.toString().takeIf { it != "All" }
        viewModel.filter(location, type, minPrice, maxPrice, amenity)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
