package com.example.newtracker
import android.content.Context // <-- ADD THIS IMPORT
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SignInActivity : AppCompatActivity() {

    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var signInButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)

        // Initialize UI components
        emailEditText = findViewById(R.id.et_email)
        passwordEditText = findViewById(R.id.et_password)
        signInButton = findViewById(R.id.btn_sign_in)

        // Set click listener for the sign in button
        signInButton.setOnClickListener {
            handleSignIn()
        }
    }

    private fun handleSignIn() {
        val email = emailEditText.text.toString().trim()
        val password = passwordEditText.text.toString().trim()

        // --- Validation ---
        if (email.isEmpty()) {
            emailEditText.error = "Email is required"
            emailEditText.requestFocus()
            return
        }

        if (password.isEmpty()) {
            passwordEditText.error = "Password is required"
            passwordEditText.requestFocus()
            return
        }

        // --- Hardcoded Credentials Check ---
        if (email == "admin@gmail.com" && password == "123456789") {
            // Credentials are correct
            Toast.makeText(this, "Sign In Successful!", Toast.LENGTH_SHORT).show()

            // --- THIS IS THE NEW CODE ---
            // Save the credentials to SharedPreferences so AccountActivity can read them
            val sharedPrefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
            with(sharedPrefs.edit()) {
                putString("USER_EMAIL", email)
                putString("USER_PASSWORD", password) // Note: Storing plain passwords is not secure for real apps
                apply() // Save the changes
            }
            // ---------------------------

            // Navigate to the main screen (Home screen)
            val intent = Intent(this, MainActivity::class.java)
            // Clear the activity stack so the user can't go back to the login screen
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()

        } else {
            // Credentials are incorrect
            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_LONG).show()
        }
    }
}