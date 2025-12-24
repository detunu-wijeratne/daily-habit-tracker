package com.example.newtracker
// TodayHabitAdapter.kt
import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
// Make sure to import your R file and your Habit data class

class TodayHabitAdapter(
    private val habits: List<Habit>,
    private val habitManager: HabitManager,
    private val onHabitUpdated: () -> Unit
) : RecyclerView.Adapter<TodayHabitAdapter.ViewHolder>() {

    /**
     * ViewHolder holds the views for each item in the list.
     */
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val habitName: TextView = view.findViewById(R.id.tv_habit_name)
        val checkBox: CheckBox = view.findViewById(R.id.cb_habit)
        val card: CardView = view.findViewById(R.id.card_habit)
        val moreOptions: ImageView = view.findViewById(R.id.iv_more_options) // The three dots
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_today_habit, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val habit = habits[position]
        holder.habitName.text = habit.name
        holder.checkBox.isChecked = habit.isCompleted

        // Set card background color
        updateCardColor(holder, habit.isCompleted)

        // Listener for the checkbox
        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            habit.isCompleted = isChecked
            habitManager.updateHabit(habit)
            updateCardColor(holder, isChecked)
            onHabitUpdated()
        }

        // --- THIS IS THE NEW CODE FOR THE POPUP MENU ---
        holder.moreOptions.setOnClickListener { view ->
            showPopupMenu(view.context, view, position)
        }
        // ---------------------------------------------
    }

    private fun updateCardColor(holder: ViewHolder, isCompleted: Boolean) {
        if (isCompleted) {
            holder.card.setCardBackgroundColor(Color.parseColor("#E0F2F1")) // light_green_background
        } else {
            holder.card.setCardBackgroundColor(Color.WHITE)
        }
    }

    private fun showPopupMenu(context: Context, view: View, position: Int) {
        val popup = PopupMenu(context, view)
        popup.inflate(R.menu.habit_item_menu) // Inflate our menu resource

        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_edit -> {
                    // Handle Edit action
                    // TODO: Open an edit dialog/screen for the habit at 'position'
                    Toast.makeText(context, "Edit clicked for: ${habits[position].name}", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.action_delete -> {
                    // Handle Delete action
                    habitManager.deleteHabit(habits[position].id)
                    onHabitUpdated()
                    Toast.makeText(
                        context,
                        "Habit deleted: ${habits[position].name}",
                        Toast.LENGTH_SHORT
                    ).show()
                    true
                }
                else -> false
            }
        }
        // Show the popup menu
        popup.show()
    }

    override fun getItemCount() = habits.size
}