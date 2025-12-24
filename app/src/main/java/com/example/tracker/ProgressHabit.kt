package com.example.newtracker
data class ProgressHabit(
    val title: String,
    val progressText: String,
    val percentage: Int,
    val isAchieved: Boolean
)