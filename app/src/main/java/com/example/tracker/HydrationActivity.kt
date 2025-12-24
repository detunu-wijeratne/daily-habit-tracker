package com.example.newtracker
// HydrationActivity.kt
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import com.google.android.material.switchmaterial.SwitchMaterial
import java.util.concurrent.TimeUnit

class HydrationActivity : AppCompatActivity() {



    private lateinit var switchReminders: SwitchMaterial
    private lateinit var spinnerInterval: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hydration)

        // Setup Toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbar_hydration)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Find views
        switchReminders = findViewById(R.id.switch_reminders)
        spinnerInterval = findViewById(R.id.spinner_interval)
        val saveButton = findViewById<Button>(R.id.btn_save_reminder)

        // Setup Spinner
        setupSpinner()

        // Load saved settings
        loadSettings()

        // Set click listener for the save button
        saveButton.setOnClickListener {
            saveSettings()
            Toast.makeText(this, "Settings saved!", Toast.LENGTH_SHORT).show()
            finish() // Go back to the previous screen
        }
    }

    private fun setupSpinner() {
        val intervals = arrayOf("Every 30 minutes", "Every hour", "Every 2 hours", "Every 4 hours")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, intervals)
        spinnerInterval.adapter = adapter
    }

    private fun saveSettings() {
        val sharedPrefs = getSharedPreferences("HydrationPrefs", Context.MODE_PRIVATE)
        with(sharedPrefs.edit()) {
            putBoolean("isReminderEnabled", switchReminders.isChecked)
            putInt("intervalPosition", spinnerInterval.selectedItemPosition)
            apply()
        }

        // Schedule or cancel the alarm based on the new settings
        if (switchReminders.isChecked) {
            scheduleReminder()
        } else {
            cancelReminder()
        }
    }

    private fun loadSettings() {
        val sharedPrefs = getSharedPreferences("HydrationPrefs", Context.MODE_PRIVATE)
        switchReminders.isChecked = sharedPrefs.getBoolean("isReminderEnabled", false)
        spinnerInterval.setSelection(sharedPrefs.getInt("intervalPosition", 1)) // Default to "Every hour"
    }

    private fun scheduleReminder() {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(this, NotificationReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            this,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val intervalPosition = spinnerInterval.selectedItemPosition
        val intervalMillis = when (intervalPosition) {
            0 -> TimeUnit.MINUTES.toMillis(30)
            1 -> TimeUnit.HOURS.toMillis(1)
            2 -> TimeUnit.HOURS.toMillis(2)
            3 -> TimeUnit.HOURS.toMillis(4)
            else -> TimeUnit.HOURS.toMillis(1)
        }

        // Set a repeating alarm
        alarmManager.setInexactRepeating(
            AlarmManager.RTC_WAKEUP,
            System.currentTimeMillis() + intervalMillis,
            intervalMillis,
            pendingIntent
        )
    }

    private fun cancelReminder() {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(this, NotificationReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            this,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_NO_CREATE
        )
        // If the alarm exists, cancel it
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent)
        }
    }

    // Handle back arrow click
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}