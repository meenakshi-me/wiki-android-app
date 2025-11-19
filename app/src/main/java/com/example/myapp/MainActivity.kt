package com.example.myapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Get views
        val searchInput = findViewById<EditText>(R.id.searchInput)
        val searchButton = findViewById<Button>(R.id.searchButton)
        val searchResults = findViewById<TextView>(R.id.searchResults)
        val featuredContent = findViewById<TextView>(R.id.featuredContent)

        // Set click listener for search button
        searchButton.setOnClickListener {
            val query = searchInput.text.toString()
            if (query.isNotEmpty()) {
                searchResults.text = "Searching for: $query\n\nThis would search Wikipedia in a real app!"
                Toast.makeText(this, "Searching: $query", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please enter a search term", Toast.LENGTH_SHORT).show()
            }
        }

        // Set sample featured content
        featuredContent.text = "🌟 Today's Featured:\n• Moon Landing 1969\n• AI Developments\n• Climate Research\n• Space Exploration"
    }
}