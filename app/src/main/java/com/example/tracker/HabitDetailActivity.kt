package com.example.newtracker // Or your actual package name

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HabitDetailActivity : AppCompatActivity() {

    private lateinit var habitManager: HabitManager
    private lateinit var habitAdapter: TodayHabitAdapter
    private val habits = mutableListOf<Habit>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_habit_detail)

        // Initialize HabitManager
        habitManager = HabitManager(this)

        // Setup Back Button
        val backButton = findViewById<ImageView>(R.id.iv_back)
        backButton.setOnClickListener {
            finish()
        }

        // Setup Vertical Habits RecyclerView with HabitManager data
        val rvTodayHabits = findViewById<RecyclerView>(R.id.rv_today_habits)
        val emptyStateLayout = findViewById<LinearLayout>(R.id.ll_empty_state)
        rvTodayHabits.layoutManager = LinearLayoutManager(this)
        
        // Load habits from HabitManager
        loadHabits()
        
        // Setup FAB
        val fabAddHabit = findViewById<FloatingActionButton>(R.id.fab_add_habit)
        fabAddHabit.setOnClickListener {
            val newHabitSheet = NewHabitBottomSheet.newInstance { newHabit ->
                // Add new habit to HabitManager
                habitManager.addHabit(newHabit)
                // Refresh the habits list
                loadHabits()
            }
            newHabitSheet.show(supportFragmentManager, "NewHabitBottomSheet")
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh habits when returning to this activity
        loadHabits()
    }

    private fun loadHabits() {
        habits.clear()
        habits.addAll(habitManager.getHabits())
        
        val rvTodayHabits = findViewById<RecyclerView>(R.id.rv_today_habits)
        val emptyStateLayout = findViewById<LinearLayout>(R.id.ll_empty_state)
        
        if (habits.isEmpty()) {
            rvTodayHabits.visibility = View.GONE
            emptyStateLayout.visibility = View.VISIBLE
        } else {
            rvTodayHabits.visibility = View.VISIBLE
            emptyStateLayout.visibility = View.GONE
            
            habitAdapter = TodayHabitAdapter(habits, habitManager) {
                // Refresh the habits list when updated
                loadHabits()
            }
            rvTodayHabits.adapter = habitAdapter
        }
    }
}