package com.example.routefinderke

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_modern)

        // Setup toolbar
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        // Retrieve the Route object from the Intent
        val route = intent.getSerializableExtra("route_data") as? Route
        Log.d("RouteFinderKE", "Detail opened for: ${route?.routeNumber}")

        // Find views using the correct IDs from activity_detail_modern.xml
        val tvDetailRoute = findViewById<TextView>(R.id.tvDetailRoute)
        val tvDetailStart = findViewById<TextView>(R.id.tvDetailStart)
        val tvDetailDestination = findViewById<TextView>(R.id.tvDetailDestination)
        val tvDetailStops = findViewById<TextView>(R.id.tvDetailStops)
        val tvDetailFare = findViewById<TextView>(R.id.tvDetailFare)

        // Populate UI
        route?.let {
            supportActionBar?.title = it.routeNumber
            tvDetailRoute.text = it.routeNumber
            tvDetailStart.text = it.startPoint
            tvDetailDestination.text = it.destination

            // Format stops as a bulleted list
            val stopsFormatted = it.stops.joinToString(separator = "\n") { stop -> "• $stop" }
            tvDetailStops.text = stopsFormatted

            tvDetailFare.text = it.fareRange
        }
    }

    // Handle back button click
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}