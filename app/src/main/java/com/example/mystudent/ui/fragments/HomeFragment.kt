package com.example.mystudent.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mystudent.data.entities.Listing
import com.example.mystudent.databinding.FragmentHomeBinding
import com.example.mystudent.ui.activities.ListingDetailActivity
import com.example.mystudent.ui.adapters.ListingAdapter
import com.example.mystudent.utils.PreferenceManager
import com.example.mystudent.viewmodel.ListingViewModel
import com.example.mystudent.viewmodel.NotificationViewModel

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ListingViewModel
    private lateinit var notificationViewModel: NotificationViewModel
    private lateinit var prefs: PreferenceManager

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[ListingViewModel::class.java]
        notificationViewModel = ViewModelProvider(this)[NotificationViewModel::class.java]
        prefs = PreferenceManager(requireContext())

        binding.tvWelcome.text = "Dumela, ${prefs.getFirstName()}!"

        val adapter = ListingAdapter { listing ->
            val intent = Intent(requireContext(), ListingDetailActivity::class.java)
            intent.putExtra("listing_id", listing.id)
            startActivity(intent)
        }

        binding.recyclerListings.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.recyclerListings.adapter = adapter

        val featuredAdapter = ListingAdapter { listing ->
            val intent = Intent(requireContext(), ListingDetailActivity::class.java)
            intent.putExtra("listing_id", listing.id)
            startActivity(intent)
        }
        binding.recyclerFeatured.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerFeatured.adapter = featuredAdapter

        viewModel.availableListings.observe(viewLifecycleOwner) { listings ->
            adapter.submitList(listings)
            featuredAdapter.submitList(listings.take(5))
            binding.swipeRefresh.isRefreshing = false
        }

        binding.swipeRefresh.setOnRefreshListener {
            Toast.makeText(requireContext(), "Refreshed", Toast.LENGTH_SHORT).show()
            binding.swipeRefresh.isRefreshing = false
        }

        binding.fabFilter.setOnClickListener {
            (parentFragmentManager.findFragmentByTag("android:switcher:${binding.root.id}:1") as? SearchFragment)
                ?: run {
                    val navView = requireActivity().findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(com.example.mystudent.R.id.bottom_nav)
                    navView?.selectedItemId = com.example.mystudent.R.id.nav_search
                }
        }

        prefs.getPreferences()?.let {
            notificationViewModel.checkForMatchingListings(it)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
