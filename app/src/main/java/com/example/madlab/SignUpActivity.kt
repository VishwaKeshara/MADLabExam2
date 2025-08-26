package com.example.madlab

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // References to views
        val emailEditText = findViewById<EditText>(R.id.editTextText3)
        val phoneEditText = findViewById<EditText>(R.id.editTextText7)
        val locationEditText = findViewById<EditText>(R.id.editTextText6)
        val passwordEditText = findViewById<EditText>(R.id.editTextText4)
        val signUpButton = findViewById<Button>(R.id.button3)
        val signInText = findViewById<TextView>(R.id.textView17)
        val googleText = findViewById<TextView>(R.id.textView23)

        // Handle SignUp button click
        signUpButton.setOnClickListener {
            val email = emailEditText.text.toString().trim()
            val phone = phoneEditText.text.toString().trim()
            val location = locationEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            if (email.isEmpty() || phone.isEmpty() || location.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            } else {
                // TODO: Replace with real signup logic (Firebase / DB)
                Toast.makeText(this, "Account created for $email", Toast.LENGTH_SHORT).show()

                // Navigate to Dashboard or SignIn after success
                val intent = Intent(this, RegisterActivity::class.java)
                startActivity(intent)
                finish()
            }
        }

        // Already have an account? → Go to SignIn
        signInText.setOnClickListener {
            val intent = Intent(this, SignInActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Google sign-in (demo)
        googleText.setOnClickListener {
            Toast.makeText(this, "Google Sign-In coming soon...", Toast.LENGTH_SHORT).show()
            // TODO: Implement Google sign-in here
        }
    }
}
