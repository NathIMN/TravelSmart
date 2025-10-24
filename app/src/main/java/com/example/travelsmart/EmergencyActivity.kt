package com.example.travelsmart

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class EmergencyActivity : ParentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_emergency)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, 0)
            insets
        }
        val emergencyCallBtn = findViewById<Button>(R.id.emergencyCallBtn)
        val policeCard = findViewById<CardView>(R.id.policeCard)
        val medicalCard = findViewById<CardView>(R.id.medicalCard)
        val fireCard = findViewById<CardView>(R.id.fireCard)
        val touristCard = findViewById<CardView>(R.id.touristCard)
        val callEmbassy1 = findViewById<Button>(R.id.callEmbassy1)
        val callEmbassy2 = findViewById<Button>(R.id.callEmbassy2)
        emergencyCallBtn.setOnClickListener { openDialer("119") }
        policeCard.setOnClickListener { openDialer("0111234567") }
        medicalCard.setOnClickListener { openDialer("0119876543") }
        fireCard.setOnClickListener { openDialer("0339876543") }
        touristCard.setOnClickListener { openDialer("0331234567") }
        callEmbassy1.setOnClickListener { openDialer("033143122222") }
        callEmbassy2.setOnClickListener { openDialer("033144513100") }
        topNavigation()
        backButton()
    }
    private fun backButton(){
        val backButton = findViewById<ImageView>(R.id.topLogo)
        backButton.setOnClickListener{
            finish()
        }
    }
    private fun openDialer(phoneNumber: String) {
        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = "tel:$phoneNumber".toUri()
        startActivity(intent)
    }
}