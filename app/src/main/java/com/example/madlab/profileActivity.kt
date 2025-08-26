package com.example.madlab

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class profileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)

        // Adjust for system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<TextView>(R.id.textBack).setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        findViewById<ImageView>(R.id.imageAppointment).setOnClickListener {
            val intent = Intent(this, ApointmentHistoryActivity::class.java)
            startActivity(intent)
        }

        findViewById<ImageView>(R.id.imageAvailability).setOnClickListener {
            val intent = Intent(this, AvailabliltyActivity::class.java)
            startActivity(intent)
        }

        findViewById<ImageView>(R.id.imageVet).setOnClickListener {
            val intent = Intent(this, VetActivity::class.java)
            startActivity(intent)
        }
    }
}
