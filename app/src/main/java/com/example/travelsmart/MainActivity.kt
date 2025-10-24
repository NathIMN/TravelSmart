package com.example.travelsmart

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : ParentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
//            window.insetsController?.let {
//                it.hide(WindowInsets.Type.navigationBars())
//                it.systemBarsBehavior =
//                    WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
//            }
//        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, 0)
            insets
        }
        topNavigation()
        bottomNavigation(R.id.navigation_home)
        cardNavigation()
    }
    private fun cardNavigation(){
        val searchCard = findViewById<CardView>(R.id.searchCard)
        searchCard.setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
        }
        val guidesCard = findViewById<CardView>(R.id.guidesCard)
        guidesCard.setOnClickListener {
            startActivity(Intent(this, GuidesActivity::class.java))
        }
        val safetyCard = findViewById<CardView>(R.id.safetyCard)
        safetyCard.setOnClickListener {
            startActivity(Intent(this, SafetyActivity::class.java))
        }
        val emergencyCard = findViewById<CardView>(R.id.emergencyCard)
        emergencyCard.setOnClickListener {
            startActivity(Intent(this, EmergencyActivity::class.java))
        }
    }
}