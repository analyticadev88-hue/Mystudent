package com.example.mystudent.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.mystudent.databinding.FragmentProfileBinding
import com.example.mystudent.ui.activities.ChatActivity
import com.example.mystudent.ui.activities.LoginActivity
import com.example.mystudent.utils.PreferenceManager
import com.example.mystudent.viewmodel.NotificationViewModel
import com.example.mystudent.viewmodel.StudentViewModel

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var studentViewModel: StudentViewModel
    private lateinit var notificationViewModel: NotificationViewModel
    private lateinit var prefs: PreferenceManager

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        studentViewModel = ViewModelProvider(this)[StudentViewModel::class.java]
        notificationViewModel = ViewModelProvider(this)[NotificationViewModel::class.java]
        prefs = PreferenceManager(requireContext())

        binding.tvName.text = prefs.getFullName()
        binding.tvStudentId.text = prefs.getStudentId()
        binding.tvEmail.text = prefs.getEmail()

        notificationViewModel.unreadCount.observe(viewLifecycleOwner) { count ->
            binding.tvNotificationBadge.text = count.toString()
            binding.tvNotificationBadge.visibility = if (count > 0) View.VISIBLE else View.GONE
        }

        binding.cardPreferences.setOnClickListener {
            Toast.makeText(requireContext(), "Preferences: ${prefs.getPreferences() ?: "None saved"}", Toast.LENGTH_SHORT).show()
        }

        binding.cardNotifications.setOnClickListener {
            notificationViewModel.markAllAsRead()
            Toast.makeText(requireContext(), "All notifications marked as read", Toast.LENGTH_SHORT).show()
        }

        binding.cardChatHistory.setOnClickListener {
            startActivity(Intent(requireContext(), ChatActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            studentViewModel.logout()
            startActivity(Intent(requireContext(), LoginActivity::class.java))
            requireActivity().finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
