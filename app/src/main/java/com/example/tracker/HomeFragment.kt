package com.example.newtracker
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
// Make sure to import all your R, models, and other classes

class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var habitManager: HabitManager
    private lateinit var habitAdapter: TodayHabitAdapter
    private val habits = mutableListOf<Habit>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize HabitManager
        habitManager = HabitManager(requireContext())

        // Setup Greeting Text
        val greetingTextView = view.findViewById<TextView>(R.id.tv_greeting)
        val fullText = "Hello, Susy!"
        val spannable = SpannableString(fullText)
        spannable.setSpan(
            ForegroundColorSpan(Color.parseColor("#F57C00")),
            7, // start of "Susy!"
            12, // end
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        greetingTextView.text = spannable

        // Setup Habit RecyclerView with HabitManager data
        val rvHabits = view.findViewById<RecyclerView>(R.id.rv_habits)
        rvHabits.layoutManager = LinearLayoutManager(context)
        
        // Load habits from HabitManager
        loadHabits()
        
        // Setup progress widget
        updateProgressWidget()

        // Setup Goal RecyclerView
        val rvGoals = view.findViewById<RecyclerView>(R.id.rv_goals)
        rvGoals.layoutManager = LinearLayoutManager(context)
        rvGoals.adapter = YourGoalAdapter(getSampleGoals())

        // Setup FAB to simply show the bottom sheet
        val fab = view.findViewById<FloatingActionButton>(R.id.fab_add)
        fab.setOnClickListener {
            val newHabitSheet = NewHabitBottomSheet.newInstance { newHabit ->
                // Add new habit to HabitManager
                habitManager.addHabit(newHabit)
                // Refresh the habits list and progress widget
                loadHabits()
                updateProgressWidget()
            }
            newHabitSheet.show(parentFragmentManager, "NewHabitBottomSheet")
        }

        // Setup "See all" navigation
        val seeAllTextView = view.findViewById<TextView>(R.id.tv_see_all_habits)
        seeAllTextView.setOnClickListener {
            val intent = Intent(activity, HabitDetailActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh habits when returning to this fragment
        loadHabits()
        updateProgressWidget()
    }

    private fun loadHabits() {
        val rvHabits = view?.findViewById<RecyclerView>(R.id.rv_habits)
        rvHabits?.let { recyclerView ->
            // Load habits from HabitManager
            habits.clear()
            habits.addAll(habitManager.getHabits())
            
            habitAdapter = TodayHabitAdapter(habits, habitManager) {
                // Refresh the habits list when updated
                loadHabits()
                updateProgressWidget()
            }
            recyclerView.adapter = habitAdapter
            
            // Update progress widget when habits are loaded
            updateProgressWidget()
        }
    }

    private fun updateProgressWidget() {
        val progressBar = view?.findViewById<ProgressBar>(R.id.progress_circular)
        val progressPercent = view?.findViewById<TextView>(R.id.tv_progress_percent)
        val progressText = view?.findViewById<TextView>(R.id.tv_progress_text)
        
        if (progressBar != null && progressPercent != null && progressText != null) {
            val totalHabits = habits.size
            val completedHabits = habits.count { it.isCompleted }
            
            val percentage = if (totalHabits > 0) {
                (completedHabits * 100) / totalHabits
            } else {
                0
            }
            
            // Update progress bar
            progressBar.progress = percentage
            
            // Update percentage text with color based on completion
            progressPercent.text = "$percentage%"
            when {
                percentage == 100 -> {
                    progressPercent.setTextColor(Color.parseColor("#4CAF50")) // Green for 100%
                    progressText.text = "🎉 All habits completed!\nGreat job today!"
                }
                percentage >= 75 -> {
                    progressPercent.setTextColor(Color.parseColor("#FF9800")) // Orange for 75%+
                    progressText.text = "$completedHabits of $totalHabits habits\ncompleted today!"
                }
                percentage >= 50 -> {
                    progressPercent.setTextColor(Color.parseColor("#FFC107")) // Yellow for 50%+
                    progressText.text = "$completedHabits of $totalHabits habits\ncompleted today!"
                }
                else -> {
                    progressPercent.setTextColor(Color.parseColor("#F44336")) // Red for <50%
                    progressText.text = "$completedHabits of $totalHabits habits\ncompleted today!"
                }
            }
            
            // Handle empty state
            if (totalHabits == 0) {
                progressPercent.text = "0%"
                progressPercent.setTextColor(Color.parseColor("#9E9E9E")) // Gray for no habits
                progressText.text = "No habits yet!\nCreate your first habit below."
            }
        }
    }

    // This function is now back inside HomeFragment
    private fun getSampleHabits(): MutableList<Habit> {
        return mutableListOf(
            Habit(name = "Meditating", isCompleted = true),
            Habit(name = "Read Philosophy", isCompleted = true),
            Habit(name = "Journaling", isCompleted = false)
        )
    }

    private fun getSampleGoals(): List<Goal> {
        return listOf(
            Goal("Finish 5 Philosophy Books", 5, 7, "Everyday"),
            Goal("Sleep before 11 pm", 5, 7, "Everyday"),
            Goal("Finish read The Hobbits", 4, 10, "Book")
        )
    }
}