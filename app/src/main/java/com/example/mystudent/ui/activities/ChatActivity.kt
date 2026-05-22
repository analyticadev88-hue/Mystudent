package com.example.mystudent.ui.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mystudent.data.entities.ChatMessage
import com.example.mystudent.databinding.ActivityChatBinding
import com.example.mystudent.ui.adapters.ChatAdapter
import com.example.mystudent.utils.PreferenceManager
import com.example.mystudent.viewmodel.ChatViewModel

class ChatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatBinding
    private lateinit var viewModel: ChatViewModel
    private lateinit var prefs: PreferenceManager
    private var listingId = -1
    private var landlordName = "Landlord"
    private var landlordId = "LANDLORD001"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[ChatViewModel::class.java]
        prefs = PreferenceManager(this)

        listingId = intent.getIntExtra("listing_id", -1)
        landlordName = intent.getStringExtra("landlord_name") ?: "Landlord"
        binding.tvLandlordName.text = landlordName
        binding.tvListingTitle.text = if (listingId != -1) "Listing #$listingId" else "General Chat"

        val studentId = prefs.getStudentId() ?: "UNKNOWN"

        val adapter = ChatAdapter(studentId)
        binding.recyclerMessages.layoutManager = LinearLayoutManager(this)
        binding.recyclerMessages.adapter = adapter

        if (listingId != -1) {
            viewModel.loadConversation(listingId, studentId, landlordId)
        }

        viewModel.messages.observe(this) {
            adapter.submitList(it)
            if (it.isNotEmpty()) binding.recyclerMessages.scrollToPosition(it.size - 1)
        }

        binding.btnSend.setOnClickListener {
            val text = binding.etMessage.text.toString().trim()
            if (text.isNotBlank()) {
                val message = ChatMessage(
                    senderId = studentId,
                    receiverId = landlordId,
                    listingId = if (listingId != -1) listingId else 0,
                    message = text
                )
                viewModel.sendMessage(message)
                binding.etMessage.text?.clear()
            }
        }

        binding.btnBack.setOnClickListener { finish() }
    }
}
