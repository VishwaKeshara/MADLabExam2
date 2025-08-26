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

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)

        // Adjust for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 🔹 Find Views
        val imageProfile = findViewById<ImageView>(R.id.imageProfile)
        val payNowBtn = findViewById<Button>(R.id.payNow)
        val textBack = findViewById<TextView>(R.id.textBack)

        // 🔹 Navigate to ProfileActivity
        imageProfile.setOnClickListener {
            val intent = Intent(this, profileActivity::class.java)
            startActivity(intent)
        }

        // 🔹 Navigate to PaymentSuccessFullActivity
        payNowBtn.setOnClickListener {
            val intent = Intent(this, PaymentSuccessFullActivity::class.java)
            startActivity(intent)
        }

        // 🔹 Navigate back to BookingActivity
        textBack.setOnClickListener {
            val intent = Intent(this, BookingActivity::class.java)
            startActivity(intent)
            finish() // optional to close current activity
        }
    }
}
