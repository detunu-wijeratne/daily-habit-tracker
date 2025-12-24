package com.example.newtracker
// AccountActivity.kt
import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.Toolbar

class AccountActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_account)

        // Setup Toolbar with back arrow
        val toolbar = findViewById<Toolbar>(R.id.toolbar_account)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener {
            // This is the action for the back arrow
            finish()
        }

        // Find views
        val nameEditText = findViewById<EditText>(R.id.et_name)
        val emailEditText = findViewById<EditText>(R.id.et_email)
        val passwordEditText = findViewById<EditText>(R.id.et_password)
        val logoutButton = findViewById<Button>(R.id.btn_logout)

        // --- Load and display the hardcoded user data ---
        // For your exam, we will use SharedPreferences to pass the email from the login screen
        val sharedPrefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val userEmail = sharedPrefs.getString("USER_EMAIL", "admin@gmail.com")
        val userPassword = sharedPrefs.getString("USER_PASSWORD", "123456789")

        emailEditText.setText(userEmail)
        passwordEditText.setText("•".repeat(userPassword?.length ?: 0)) // Show dots for password
        // You can add a name as well if you want to store it
        nameEditText.setText("Susy")

        // Set logout button click listener
        logoutButton.setOnClickListener {
            // Create a confirmation dialog
            AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to log out?")
                .setPositiveButton("Logout") { _, _ ->
                    // User confirmed, perform logout
                    performLogout()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    private fun performLogout() {
        // Here you would clear any saved user data
        // For this exam, we don't have much to clear, but it's good practice
        val sharedPrefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        sharedPrefs.edit().clear().apply()

        // Navigate back to the SignInActivity
        val intent = Intent(this, SignInActivity::class.java)
        // These flags clear the entire app history, so the user can't press "back" to get into the app again
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish() // Close this activity
    }
}