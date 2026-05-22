package com.example.mystudent.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.mystudent.data.entities.ChatMessage
import com.example.mystudent.databinding.ItemChatMessageBinding
import com.example.mystudent.utils.DateUtils

class ChatAdapter(private val currentUserId: String) :
    ListAdapter<ChatMessage, ChatAdapter.ViewHolder>(DiffCallback()) {

    companion object {
        private const val TYPE_SENT = 1
        private const val TYPE_RECEIVED = 2
    }

    override fun getItemViewType(position: Int): Int {
        return if (getItem(position).senderId == currentUserId) TYPE_SENT else TYPE_RECEIVED
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemChatMessageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position), getItemViewType(position))
    }

    inner class ViewHolder(private val binding: ItemChatMessageBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(message: ChatMessage, viewType: Int) {
            if (viewType == TYPE_SENT) {
                binding.layoutSent.visibility = View.VISIBLE
                binding.layoutReceived.visibility = View.GONE
                binding.tvSentMessage.text = message.message
                binding.tvSentTime.text = DateUtils.formatTime(message.timestamp)
            } else {
                binding.layoutSent.visibility = View.GONE
                binding.layoutReceived.visibility = View.VISIBLE
                binding.tvReceivedMessage.text = message.message
                binding.tvReceivedTime.text = DateUtils.formatTime(message.timestamp)
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ChatMessage>() {
        override fun areItemsTheSame(oldItem: ChatMessage, newItem: ChatMessage) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: ChatMessage, newItem: ChatMessage) = oldItem == newItem
    }
}
