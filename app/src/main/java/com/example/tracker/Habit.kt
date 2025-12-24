package com.example.newtracker

import java.util.UUID

data class Habit(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val goal: String = "",
    val period: String = "1 Month (30 Days)",
    val habitType: String = "Everyday",
    var isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)