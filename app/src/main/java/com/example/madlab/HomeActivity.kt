package com.example.madlab

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ImageView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 🔥 Find ImageViews
        val imageProfile = findViewById<ImageView>(R.id.imageProfile)
        val imageCheckups = findViewById<ImageView>(R.id.imageView6)
        val imageMap = findViewById<ImageView>(R.id.imageMap)
        val imageAvailability = findViewById<ImageView>(R.id.imageAvailability)


        imageAvailability.setOnClickListener {
            val intent = Intent(this, AvailabliltyActivity::class.java)
            startActivity(intent)
        }

        // 👉 Navigate to ProfileActivity
        imageProfile.setOnClickListener {
            val intent = Intent(this, profileActivity::class.java)
            startActivity(intent)
        }

        // 👉 Navigate to CheckupsActivity
        imageCheckups.setOnClickListener {
            val intent = Intent(this, checkupsActivity::class.java)
            startActivity(intent)
        }

        // 👉 Navigate to MapActivity
        imageMap.setOnClickListener {
            val intent = Intent(this, MapActivity::class.java)
            startActivity(intent)
        }
    }
}
