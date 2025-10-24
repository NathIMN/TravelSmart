package com.example.travelsmart

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.view.inputmethod.EditorInfo
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.textfield.TextInputEditText

class SearchActivity : ParentActivity() {

    private lateinit var parisCard: CardView
    private lateinit var tokyoCard: CardView
    private lateinit var newYorkCard: CardView
    private lateinit var londonCard: CardView
    private lateinit var dubaiCard: CardView
    private lateinit var searchInput: TextInputEditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_search)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, 0)
            insets
        }
        topNavigation()
        bottomNavigation(R.id.navigation_search)
        setupViews()
        setupClickListeners()
    }
    private fun setupViews() {
        parisCard = findViewById(R.id.parisCard)
        tokyoCard = findViewById(R.id.tokyoCard)
        newYorkCard = findViewById(R.id.newYorkCard)
        londonCard = findViewById(R.id.londonCard)
        dubaiCard = findViewById(R.id.dubaiCard)
        searchInput = findViewById(R.id.searchInput)
    }

    private fun setupClickListeners() {
        parisCard.setOnClickListener {
            showDestinationDetails(createParisDestination())
        }

        tokyoCard.setOnClickListener {
            showDestinationDetails(createTokyoDestination())
        }

        newYorkCard.setOnClickListener {
            showDestinationDetails(createNewYorkDestination())
        }

        londonCard.setOnClickListener {
            showDestinationDetails(createLondonDestination())
        }

        dubaiCard.setOnClickListener {
            showDestinationDetails(createDubaiDestination())
        }

        searchInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                val query = searchInput.text.toString().trim()
                if (query.isNotEmpty()) {
                    when (query.lowercase()) {
                        "paris" -> showDestinationDetails(createParisDestination())
                        "tokyo" -> showDestinationDetails(createTokyoDestination())
                        "newyork" -> showDestinationDetails(createNewYorkDestination())
                        "new york" -> showDestinationDetails(createNewYorkDestination())
                        "london" -> showDestinationDetails(createLondonDestination())
                        "dubai" -> showDestinationDetails(createDubaiDestination())
                    }
                }
                true
            } else {
                false
            }
        }
    }

    private fun showDestinationDetails(destination: Destination) {
        val fragment = DestinationDetailFragment.newInstance(destination)

        supportFragmentManager.beginTransaction()
            .replace(R.id.main, fragment)
            .addToBackStack(null)
            .commit()

        findViewById<View>(R.id.topBar).visibility = View.GONE
        findViewById<View>(R.id.navBar).visibility = View.GONE
    }

    private fun createParisDestination(): Destination {
        return Destination(
            id = 1,
            name = "Paris, France",
            shortDescription = "City of Light and Romance",
            fullDescription = "Paris, the capital of France, is a major European city and a global center for art, fashion, gastronomy and culture. Its 19th-century cityscape is crisscrossed by wide boulevards and the River Seine. The city is known for its cafe culture and designer boutiques along the Rue du Faubourg Saint-Honoré.",
            imageResource = R.drawable.paris_thumbnail,
            safetyLevel = "Safe",
            bestTimeToVisit = "April to June and September to November",
            averageCost = "$100 - $200 USD",
            topAttractions = listOf("Eiffel Tower", "Louvre Museum", "Notre-Dame Cathedral", "Champs-Élysées", "Arc de Triomphe")
        )
    }

    private fun createTokyoDestination(): Destination {
        return Destination(
            id = 2,
            name = "Tokyo, Japan",
            shortDescription = "Modern metropolis meets tradition",
            fullDescription = "Tokyo, Japan's busy capital, mixes the ultramodern and the traditional, from neon-lit skyscrapers to historic temples. The opulent Meiji Shinto Shrine is known for its towering gate and surrounding woods. The Imperial Palace sits amid large public gardens.",
            imageResource = R.drawable.tokyo_thumbnail,
            safetyLevel = "Very Safe",
            bestTimeToVisit = "March to May and September to November",
            averageCost = "$80 - $150 USD",
            topAttractions = listOf("Senso-ji Temple", "Tokyo Tower", "Shibuya Crossing", "Meiji Shrine", "Tsukiji Fish Market")
        )
    }

    private fun createNewYorkDestination(): Destination {
        return Destination(
            id = 3,
            name = "New York, USA",
            shortDescription = "The city that never sleeps",
            fullDescription = "New York City comprises 5 boroughs sitting where the Hudson River meets the Atlantic Ocean. At its core is Manhattan, a densely populated borough that's among the world's major commercial, financial and cultural centers.",
            imageResource = R.drawable.newyork_thumbnail,
            safetyLevel = "Moderate",
            bestTimeToVisit = "April to June and September to November",
            averageCost = "$120 - $250 USD",
            topAttractions = listOf("Statue of Liberty", "Central Park", "Times Square", "Empire State Building", "Brooklyn Bridge")
        )
    }

    private fun createLondonDestination(): Destination {
        return Destination(
            id = 4,
            name = "London, UK",
            shortDescription = "Historic charm meets modern culture",
            fullDescription = "London, the capital of England and the United Kingdom, is a 21st-century city with history stretching back to Roman times. At its centre stand the imposing Houses of Parliament, the iconic 'Big Ben' clock tower and Westminster Abbey.",
            imageResource = R.drawable.london_thumbnail,
            safetyLevel = "Safe",
            bestTimeToVisit = "May to September",
            averageCost = "$90 - $180 USD",
            topAttractions = listOf("Big Ben", "London Eye", "Tower of London", "Buckingham Palace", "British Museum")
        )
    }

    private fun createDubaiDestination(): Destination {
        return Destination(
            id = 5,
            name = "Dubai, UAE",
            shortDescription = "Luxury and innovation in the desert",
            fullDescription = "Dubai is a city and emirate in the United Arab Emirates known for luxury shopping, ultramodern architecture and a lively nightlife scene. Burj Khalifa, an 830m-tall tower, dominates the skyscraper-filled skyline.",
            imageResource = R.drawable.dubai_thumbnail,
            safetyLevel = "Very Safe",
            bestTimeToVisit = "November to March",
            averageCost = "$150 - $300 USD",
            topAttractions = listOf("Burj Khalifa", "Dubai Mall", "Palm Jumeirah", "Burj Al Arab", "Dubai Marina")
        )
    }
}