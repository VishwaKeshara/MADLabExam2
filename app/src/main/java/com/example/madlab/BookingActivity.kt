package com.example.madlab

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class BookingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_booking)

        // Handle padding for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 🔹 Find views
        val bookNowButton = findViewById<Button>(R.id.bookNow)
        val imageLogo = findViewById<ImageView>(R.id.imageLogo)
        val textBack = findViewById<TextView>(R.id.textBack)

        // 🔹 Navigate to PaymentActivity
        bookNowButton.setOnClickListener {
            val intent = Intent(this, PaymentActivity::class.java)
            startActivity(intent)
        }

        // 🔹 Navigate to ProfileActivity
        imageLogo.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        // 🔹 Navigate back to CheckupsActivity
        textBack.setOnClickListener {
            val intent = Intent(this, checkupsActivity::class.java)
            startActivity(intent)
            finish() // optional: close current activity
        }
    }
}
