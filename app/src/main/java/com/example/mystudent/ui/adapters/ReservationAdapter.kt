package com.example.mystudent.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.mystudent.data.entities.Reservation
import com.example.mystudent.databinding.ItemReservationBinding
import com.example.mystudent.utils.DateUtils

class ReservationAdapter(private val onClick: (Reservation) -> Unit) :
    ListAdapter<Reservation, ReservationAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemReservationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemReservationBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(reservation: Reservation) {
            binding.tvRefNumber.text = reservation.referenceNumber
            binding.tvAmount.text = "BWP ${reservation.amount.toInt()}"
            binding.tvStatus.text = reservation.paymentStatus.uppercase()
            binding.tvDate.text = DateUtils.formatDate(reservation.reservedAt)
            binding.root.setOnClickListener { onClick(reservation) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Reservation>() {
        override fun areItemsTheSame(oldItem: Reservation, newItem: Reservation) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Reservation, newItem: Reservation) = oldItem == newItem
    }
}
