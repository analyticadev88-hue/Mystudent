package com.example.mystudent.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mystudent.data.entities.Listing
import com.example.mystudent.databinding.ItemListingBinding

class ListingAdapter(private val onClick: (Listing) -> Unit) :
    ListAdapter<Listing, ListingAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemListingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemListingBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(listing: Listing) {
            binding.tvTitle.text = listing.title
            binding.tvPrice.text = "BWP ${listing.price.toInt()}"
            binding.tvLocation.text = listing.location
            binding.tvType.text = listing.type
            Glide.with(binding.root).load(listing.imageUrl).placeholder(android.R.drawable.ic_menu_gallery).into(binding.ivImage)
            binding.root.setOnClickListener { onClick(listing) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Listing>() {
        override fun areItemsTheSame(oldItem: Listing, newItem: Listing) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Listing, newItem: Listing) = oldItem == newItem
    }
}
