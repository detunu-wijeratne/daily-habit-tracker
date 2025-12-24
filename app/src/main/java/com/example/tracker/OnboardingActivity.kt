package com.example.newtracker

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class OnboardingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        val getStartedButton = findViewById<Button>(R.id.btn_get_started)

        getStartedButton.setOnClickListener {
            // Create an Intent to start the SignInActivity
            val intent = Intent(this, SignInActivity::class.java)
            startActivity(intent)
            // Finish this activity so the user can't go back to it
            finish()
        }
    }
}