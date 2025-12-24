package com.example.newtracker
import androidx.annotation.DrawableRes

data class MoodEntry(
    @DrawableRes val emojiResId: Int,
    val moodName: String,
    val timestamp: Long,
    val note: String? = null // This field is for the optional note
)