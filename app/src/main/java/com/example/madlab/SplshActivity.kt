package com.example.madlab

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button

class SplshActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splsh)

        // Handle edge-to-edge system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Reference your "Get Start" button
        val getStartBtn = findViewById<Button>(R.id.button2)

        // Navigate to next activity (replace MainActivity with your target activity)
        getStartBtn.setOnClickListener {
            val intent = Intent(this, OnBoard1Activity::class.java)
            startActivity(intent)
            finish() // Optional: close splash so back button won’t return here
        }
    }
}
