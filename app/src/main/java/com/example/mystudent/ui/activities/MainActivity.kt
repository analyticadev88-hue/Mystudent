package com.example.mystudent.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mystudent.R
import com.example.mystudent.databinding.ActivityMainBinding
import com.example.mystudent.ui.fragments.HomeFragment
import com.example.mystudent.ui.fragments.ProfileFragment
import com.example.mystudent.ui.fragments.ReservationsFragment
import com.example.mystudent.ui.fragments.SearchFragment
import com.example.mystudent.utils.PreferenceManager

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefs: PreferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefs = PreferenceManager(this)
        if (!prefs.isLoggedIn()) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host_fragment, HomeFragment())
                        .commit()
                    true
                }
                R.id.nav_search -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host_fragment, SearchFragment())
                        .commit()
                    true
                }
                R.id.nav_reservations -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host_fragment, ReservationsFragment())
                        .commit()
                    true
                }
                R.id.nav_profile -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host_fragment, ProfileFragment())
                        .commit()
                    true
                }
                else -> false
            }
        }

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.nav_host_fragment, HomeFragment())
                .commit()
            binding.bottomNav.selectedItemId = R.id.nav_home
        }
    }
}
