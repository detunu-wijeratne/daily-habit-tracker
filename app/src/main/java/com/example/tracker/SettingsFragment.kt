package com.example.newtracker
// SettingsFragment.kt
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.RelativeLayout
import android.widget.Toast
import androidx.fragment.app.Fragment

class SettingsFragment : Fragment(R.layout.fragment_settings) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val accountButton = view.findViewById<RelativeLayout>(R.id.setting_account)
        val termsButton = view.findViewById<RelativeLayout>(R.id.setting_terms)
        val policyButton = view.findViewById<RelativeLayout>(R.id.setting_policy)
        val aboutButton = view.findViewById<RelativeLayout>(R.id.setting_about)

        accountButton.setOnClickListener {
            // This now opens our new AccountActivity
            val intent = Intent(activity, AccountActivity::class.java)
            startActivity(intent)
        }

        termsButton.setOnClickListener {
            // TODO: Navigate to TermsActivity or show a dialog
            Toast.makeText(context, "Term and Condition clicked", Toast.LENGTH_SHORT).show()
        }

        policyButton.setOnClickListener {
            // TODO: Navigate to PolicyActivity or show a dialog
            Toast.makeText(context, "Policy clicked", Toast.LENGTH_SHORT).show()
        }

        aboutButton.setOnClickListener {
            // TODO: Navigate to AboutActivity or show a dialog
            Toast.makeText(context, "About App clicked", Toast.LENGTH_SHORT).show()
        }
    }
}