package com.example.mystudent.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mystudent.databinding.FragmentReservationsBinding
import com.example.mystudent.ui.activities.ReservationActivity
import com.example.mystudent.ui.adapters.ReservationAdapter
import com.example.mystudent.utils.PreferenceManager
import com.example.mystudent.viewmodel.ReservationViewModel

class ReservationsFragment : Fragment() {

    private var _binding: FragmentReservationsBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ReservationViewModel
    private lateinit var prefs: PreferenceManager

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentReservationsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[ReservationViewModel::class.java]
        prefs = PreferenceManager(requireContext())

        val adapter = ReservationAdapter { reservation ->
            val intent = Intent(requireContext(), ReservationActivity::class.java)
            intent.putExtra("reservation_id", reservation.id)
            intent.putExtra("view_mode", true)
            startActivity(intent)
        }
        binding.recyclerReservations.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerReservations.adapter = adapter

        prefs.getStudentId()?.let { studentId ->
            viewModel.loadReservations(studentId)
        }

        viewModel.reservations.observe(viewLifecycleOwner) { reservations ->
            adapter.submitList(reservations)
            binding.tvEmpty.visibility = if (reservations.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
