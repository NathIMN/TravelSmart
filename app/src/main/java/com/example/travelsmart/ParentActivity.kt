package com.example.travelsmart

import android.content.Intent
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

open class ParentActivity : AppCompatActivity() {
    public fun topNavigation() {
        val notifsView = findViewById<ImageView>(R.id.notifsView)
        notifsView.setOnClickListener {
            startActivity(Intent(this, NotifsActivity::class.java))
        }
        val profileView = findViewById<ImageView>(R.id.profileView)
        profileView.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
    public fun bottomNavigation(id : Int) {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = id
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    true
                }
                R.id.navigation_search -> {
                    startActivity(Intent(this, SearchActivity::class.java))
                    true
                }
                R.id.navigation_guides -> {
                    startActivity(Intent(this, GuidesActivity::class.java))
                    true
                }
                R.id.navigation_safety -> {
                    startActivity(Intent(this, SafetyActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}