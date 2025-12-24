package com.example.newtracker
// ProgressActivity.kt
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProgressActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_progress)

        // Setup Toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbar_progress)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true) // Show back arrow
        supportActionBar?.setDisplayShowTitleEnabled(true) // Show title

        // Setup RecyclerView
        val rvProgress = findViewById<RecyclerView>(R.id.rv_progress_habits)
        rvProgress.layoutManager = LinearLayoutManager(this)
        rvProgress.adapter = ProgressAdapter(this, getSampleProgressData())
    }

    // Handle back arrow click
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish() // Go back to the previous screen
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    private fun getSampleProgressData(): List<ProgressHabit> {
        return listOf(
            ProgressHabit("Journaling everyday", "7 from 7 days target", 100, true),
            ProgressHabit("Cooking Practice", "7 from 7 days target", 100, true),
            ProgressHabit("Vitamin", "5 from 7 days target", 70, false)
        )
    }
}