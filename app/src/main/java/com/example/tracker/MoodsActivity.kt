package com.example.newtracker
// MoodsActivity.kt
import android.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.widget.DatePicker
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class MoodsActivity : AppCompatActivity() {

    private lateinit var moodAdapter: MoodAdapter
    private val moodList = mutableListOf<MoodEntry>()
    private lateinit var rvMoodHistory: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_moods)

        // Setup Toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbar_moods)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Initialize RecyclerView
        rvMoodHistory = findViewById(R.id.rv_mood_history)
        setupRecyclerView()
        
        // Setup mood chart
        updateMoodChart()

        // Setup emoji click listeners to show the dialog
        findViewById<ImageView>(R.id.emoji_happy).setOnClickListener {
            showLogMoodDialog(R.drawable.ic_emoji_happy, "Happy")
        }
        findViewById<ImageView>(R.id.emoji_neutral).setOnClickListener {
            showLogMoodDialog(R.drawable.ic_emoji_neutral, "Neutral")
        }
        findViewById<ImageView>(R.id.emoji_sad).setOnClickListener {
            showLogMoodDialog(R.drawable.ic_emoji_sad, "Sad")
        }
        findViewById<ImageView>(R.id.emoji_excited).setOnClickListener {
            showLogMoodDialog(R.drawable.ic_emoji_excited, "Excited")
        }
    }

    private fun showLogMoodDialog(emojiResId: Int, moodName: String) {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_log_mood, null)
        val datePicker = dialogView.findViewById<DatePicker>(R.id.date_picker)
        val noteEditText = dialogView.findViewById<EditText>(R.id.et_mood_note)
        val titleTextView = dialogView.findViewById<TextView>(R.id.tv_dialog_title)

        titleTextView.text = "Log your '$moodName' mood"

        AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton("Save") { _, _ ->
                // Get the selected date from the DatePicker
                val calendar = Calendar.getInstance()
                calendar.set(datePicker.year, datePicker.month, datePicker.dayOfMonth)
                val selectedTimestamp = calendar.timeInMillis
                val note = noteEditText.text.toString().trim()

                // Log the mood with the chosen date and note
                logMood(emojiResId, moodName, selectedTimestamp, note)
            }
            .setNegativeButton("Cancel", null)
            .create()
            .show()
    }

    private fun setupRecyclerView() {
        moodList.addAll(getSampleMoods())
        moodAdapter = MoodAdapter(moodList)
        rvMoodHistory.layoutManager = LinearLayoutManager(this)
        rvMoodHistory.adapter = moodAdapter
    }

    private fun logMood(emojiResId: Int, moodName: String, timestamp: Long, note: String?) {
        val newEntry = MoodEntry(emojiResId, moodName, timestamp, note)
        moodList.add(newEntry)

        // Sort the list by date, newest first
        moodList.sortByDescending { it.timestamp }

        // Notify the adapter that the entire dataset has changed
        moodAdapter.notifyDataSetChanged()
        
        // Update the mood chart
        updateMoodChart()

        Toast.makeText(this, "$moodName mood logged!", Toast.LENGTH_SHORT).show()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    private fun updateMoodChart() {
        val chartPlaceholder = findViewById<TextView>(R.id.tv_chart_placeholder)
        val barChart = findViewById<LinearLayout>(R.id.ll_bar_chart)
        
        // Count moods by type for the last 7 days
        val sevenDaysAgo = System.currentTimeMillis() - (7 * 24 * 60 * 60 * 1000)
        val recentMoods = moodList.filter { it.timestamp >= sevenDaysAgo }
        
        val happyCount = recentMoods.count { it.moodName == "Happy" }
        val neutralCount = recentMoods.count { it.moodName == "Neutral" }
        val sadCount = recentMoods.count { it.moodName == "Sad" }
        val excitedCount = recentMoods.count { it.moodName == "Excited" }
        
        val totalMoods = happyCount + neutralCount + sadCount + excitedCount
        
        if (totalMoods == 0) {
            // Show placeholder when no moods
            chartPlaceholder.visibility = View.VISIBLE
            barChart.visibility = View.GONE
        } else {
            // Show chart
            chartPlaceholder.visibility = View.GONE
            barChart.visibility = View.VISIBLE
            
            // Update bar heights and counts
            updateBarChart(happyCount, neutralCount, sadCount, excitedCount, totalMoods)
        }
    }
    
    private fun updateBarChart(happy: Int, neutral: Int, sad: Int, excited: Int, total: Int) {
        val maxHeight = 100 // Maximum height in dp
        
        // Update Happy bar
        val happyBar = findViewById<View>(R.id.bar_happy)
        val happyCount = findViewById<TextView>(R.id.tv_happy_count)
        val happyHeight = if (total > 0) (happy * maxHeight) / total else 0
        updateBarHeight(happyBar, happyHeight)
        happyCount.text = happy.toString()
        
        // Update Neutral bar
        val neutralBar = findViewById<View>(R.id.bar_neutral)
        val neutralCount = findViewById<TextView>(R.id.tv_neutral_count)
        val neutralHeight = if (total > 0) (neutral * maxHeight) / total else 0
        updateBarHeight(neutralBar, neutralHeight)
        neutralCount.text = neutral.toString()
        
        // Update Sad bar
        val sadBar = findViewById<View>(R.id.bar_sad)
        val sadCount = findViewById<TextView>(R.id.tv_sad_count)
        val sadHeight = if (total > 0) (sad * maxHeight) / total else 0
        updateBarHeight(sadBar, sadHeight)
        sadCount.text = sad.toString()
        
        // Update Excited bar
        val excitedBar = findViewById<View>(R.id.bar_excited)
        val excitedCount = findViewById<TextView>(R.id.tv_excited_count)
        val excitedHeight = if (total > 0) (excited * maxHeight) / total else 0
        updateBarHeight(excitedBar, excitedHeight)
        excitedCount.text = excited.toString()
    }
    
    private fun updateBarHeight(bar: View, height: Int) {
        val layoutParams = bar.layoutParams
        layoutParams.height = height
        bar.layoutParams = layoutParams
    }

    private fun getSampleMoods(): List<MoodEntry> {
        val calendar = Calendar.getInstance()
        val today = calendar.timeInMillis
        calendar.add(Calendar.DAY_OF_YEAR, -1)
        val yesterday = calendar.timeInMillis
        calendar.add(Calendar.DAY_OF_YEAR, -1)
        val twoDaysAgo = calendar.timeInMillis
        calendar.add(Calendar.DAY_OF_YEAR, -1)
        val threeDaysAgo = calendar.timeInMillis
        calendar.add(Calendar.DAY_OF_YEAR, -1)
        val fourDaysAgo = calendar.timeInMillis

        return listOf(
            MoodEntry(R.drawable.ic_emoji_happy, "Happy", today, "Great day!"),
            MoodEntry(R.drawable.ic_emoji_excited, "Excited", yesterday, "Finished the lab exam!"),
            MoodEntry(R.drawable.ic_emoji_neutral, "Neutral", twoDaysAgo, "Regular day"),
            MoodEntry(R.drawable.ic_emoji_happy, "Happy", threeDaysAgo, "Had fun with friends"),
            MoodEntry(R.drawable.ic_emoji_sad, "Sad", fourDaysAgo, "Not feeling well")
        )
    }
}