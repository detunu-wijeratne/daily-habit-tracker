package com.example.newtracker
// StatsFragment.kt
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class StatsFragment : Fragment(R.layout.fragment_stats) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val progressButton = view.findViewById<Button>(R.id.btn_progress)
        val moodsButton = view.findViewById<Button>(R.id.btn_your_moods)
        val hydrationButton = view.findViewById<Button>(R.id.btn_hydration_reminder)

        progressButton.setOnClickListener {
            val intent = Intent(activity, ProgressActivity::class.java)
            startActivity(intent)
        }

        moodsButton.setOnClickListener {
            val intent = Intent(activity, MoodsActivity::class.java)
            startActivity(intent)
        }

        hydrationButton.setOnClickListener {
            val intent = Intent(activity, HydrationActivity::class.java)
            startActivity(intent)
        }
    }
}