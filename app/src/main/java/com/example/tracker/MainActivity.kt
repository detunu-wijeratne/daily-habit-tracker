package com.example.newtracker
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

// Make sure these imports are present and correct
// import com.example.tracker.R
// import com.example.tracker.HomeFragment
// import com.example.tracker.StatsFragment
// import com.example.tracker.PlaceholderFragment // Add this back if you uncomment settings

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find the BottomNavigationView from your layout
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Set the listener to handle clicks on the navigation items
        bottomNavigation.setOnItemSelectedListener { item ->
            val selectedFragment: Fragment = when (item.itemId) {
                R.id.navigation_stats -> StatsFragment()
                R.id.navigation_settings -> SettingsFragment()
                // Default to HomeFragment for the home item or any other case
                else -> HomeFragment()
            }
            loadFragment(selectedFragment)
            true
        }

        // Load the HomeFragment by default when the activity is first created.
        // This also highlights the "Home" icon.
        if (savedInstanceState == null) {
            bottomNavigation.selectedItemId = R.id.navigation_home
        }
    }

    // A helper function to swap fragments in the container
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}