package com.example.routefinderke

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var routeAdapter: RouteAdapter
    private lateinit var routeList: List<Route>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Setup toolbar
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "RouteFinderKE"

        // Initialize data
        routeList = populateRoutes()

        // Setup RecyclerView
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager = LinearLayoutManager(this)
        routeAdapter = RouteAdapter(routeList)
        recyclerView.adapter = routeAdapter

        // Setup search functionality
        val searchEditText = findViewById<EditText>(R.id.searchEditText)
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                routeAdapter.filter(s.toString())
            }
        })
    }

    // Static data source from the provided catalog
    private fun populateRoutes(): List<Route> {
        return listOf(
            Route("7C", "CBD", "Pipeline", listOf("Imara Daima", "Cabanas"), "KSh 50-80"),
            Route("23", "CBD", "Ngong", listOf("Adams", "Karen"), "KSh 60-100"),
            Route("105", "CBD", "Thika", listOf("Githurai", "Juja"), "KSh 80-120"),
            Route("4W", "CBD", "Westlands", listOf("Museum", "Mpaka Rd"), "KSh 40-50"),
            Route("33B", "CBD", "Embakasi", listOf("Fedha", "Nyayo Estate"), "KSh 50-70")
        )
    }
}