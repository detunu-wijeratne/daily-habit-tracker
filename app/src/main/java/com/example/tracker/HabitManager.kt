package com.example.newtracker

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject

class HabitManager(private val context: Context) {
    private val sharedPreferences: SharedPreferences = 
        context.getSharedPreferences("HABIT_PREFS", Context.MODE_PRIVATE)
    private val habitsKey = "HABITS_LIST"

    fun saveHabits(habits: List<Habit>) {
        val habitsJsonArray = JSONArray()
        for (habit in habits) {
            val habitJson = JSONObject().apply {
                put("id", habit.id)
                put("name", habit.name)
                put("goal", habit.goal)
                put("period", habit.period)
                put("habitType", habit.habitType)
                put("isCompleted", habit.isCompleted)
                put("createdAt", habit.createdAt)
            }
            habitsJsonArray.put(habitJson)
        }
        sharedPreferences.edit().putString(habitsKey, habitsJsonArray.toString()).apply()
    }

    fun getHabits(): MutableList<Habit> {
        val habitsJson = sharedPreferences.getString(habitsKey, null)
        return if (habitsJson != null) {
            try {
                val habitsJsonArray = JSONArray(habitsJson)
                val habits = mutableListOf<Habit>()
                for (i in 0 until habitsJsonArray.length()) {
                    val habitJson = habitsJsonArray.getJSONObject(i)
                    val habit = Habit(
                        id = habitJson.getString("id"),
                        name = habitJson.getString("name"),
                        goal = habitJson.optString("goal", ""),
                        period = habitJson.optString("period", "1 Month (30 Days)"),
                        habitType = habitJson.optString("habitType", "Everyday"),
                        isCompleted = habitJson.optBoolean("isCompleted", false),
                        createdAt = habitJson.optLong("createdAt", System.currentTimeMillis())
                    )
                    habits.add(habit)
                }
                habits
            } catch (e: Exception) {
                getDefaultHabits()
            }
        } else {
            getDefaultHabits()
        }
    }

    fun addHabit(habit: Habit) {
        val habits = getHabits()
        habits.add(habit)
        saveHabits(habits)
    }

    fun updateHabit(updatedHabit: Habit) {
        val habits = getHabits()
        val index = habits.indexOfFirst { it.id == updatedHabit.id }
        if (index != -1) {
            habits[index] = updatedHabit
            saveHabits(habits)
        }
    }

    fun deleteHabit(habitId: String) {
        val habits = getHabits()
        habits.removeAll { it.id == habitId }
        saveHabits(habits)
    }

    fun toggleHabitCompletion(habitId: String) {
        val habits = getHabits()
        val habit = habits.find { it.id == habitId }
        habit?.let {
            val updatedHabit = it.copy(isCompleted = !it.isCompleted)
            updateHabit(updatedHabit)
        }
    }

    fun clearAllHabits() {
        sharedPreferences.edit().remove(habitsKey).apply()
    }

    fun hasHabits(): Boolean {
        return getHabits().isNotEmpty()
    }

    private fun getDefaultHabits(): MutableList<Habit> {
        return mutableListOf(
            Habit(name = "Meditating", goal = "Daily meditation practice", isCompleted = true),
            Habit(name = "Read Philosophy", goal = "Read philosophy books", isCompleted = true),
            Habit(name = "Journaling", goal = "Write daily journal entries", isCompleted = false)
        )
    }
}
