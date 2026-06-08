package com.example.foododeringapp

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // 1. ListView එක සැකසීම
        val profileListView = findViewById<ListView>(R.id.profileListView)
        val profileOptions = arrayOf("My Orders", "Shipping Address", "Payment Methods", "Settings")
        val listAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, profileOptions)
        profileListView.adapter = listAdapter

        profileListView.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "${profileOptions[position]} Clicked!", Toast.LENGTH_SHORT).show()
        }

        // 2. Bottom Navigation එක සැකසීම (ආපහු Home යන්න)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNavigation.selectedItemId = R.id.nav_profile // Profile බටන් එක active කරලා පෙන්වන්න

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // 🏠 ආපහු පරණ Home පිටුවට යනවා
                    val intent = Intent(this, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP // පරණ පිටු Stack එක අයින් කරන්න
                    startActivity(intent)
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                    finish()
                    true
                }
                R.id.nav_profile -> true
                else -> false
            }
        }
    }
}