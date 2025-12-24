package com.example.newtracker

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // This Handler will delay the start of the next Activity.
        Handler(Looper.getMainLooper()).postDelayed({
            // Create an Intent to start the SignInActivity
            val intent = Intent(this, OnboardingActivity::class.java)
            startActivity(intent)

            // Finish this activity so the user can't press "back" to return to it
            finish()
        }, 2000) // 2000 milliseconds = 2 seconds
    }
}