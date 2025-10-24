package com.example.travelsmart

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.core.net.toUri

class GuidesActivity : ParentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_guides)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, 0)
            insets
        }
        val contactButton1 = findViewById<Button>(R.id.contactButton1)
        val contactButton2 = findViewById<Button>(R.id.contactButton2)
        val contactButton3 = findViewById<Button>(R.id.contactButton3)
        val contactButton4 = findViewById<Button>(R.id.contactButton4)
        contactButton1.setOnClickListener { openDialer("1234567890") }
        contactButton2.setOnClickListener { openDialer("0987654321") }
        contactButton3.setOnClickListener { openDialer("1112223333") }
        contactButton4.setOnClickListener { openDialer("4445556666") }
        topNavigation()
        bottomNavigation(R.id.navigation_guides)
    }
    private fun openDialer(phoneNumber: String) {
        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = "tel:$phoneNumber".toUri()
        startActivity(intent)
    }
}