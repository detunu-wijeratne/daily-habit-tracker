package com.example.newtracker
// ProgressAdapter.kt
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class ProgressAdapter(private val context: Context, private val habits: List<ProgressHabit>) :
    RecyclerView.Adapter<ProgressAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val percentageText: TextView = view.findViewById(R.id.tv_percentage_item)
        val progressBar: ProgressBar = view.findViewById(R.id.progress_circular_item)
        val title: TextView = view.findViewById(R.id.tv_habit_title_item)
        val subtitle: TextView = view.findViewById(R.id.tv_habit_subtitle_item)
        val statusChip: TextView = view.findViewById(R.id.tv_status_chip)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_progress_habit, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val habit = habits[position]

        holder.percentageText.text = "${habit.percentage}%"
        holder.progressBar.progress = habit.percentage
        holder.title.text = habit.title
        holder.subtitle.text = habit.progressText

        if (habit.isAchieved) {
            holder.statusChip.text = "Achieved"
            holder.statusChip.background = ContextCompat.getDrawable(context, R.drawable.chip_background_achieved)
            holder.statusChip.setTextColor(ContextCompat.getColor(context, R.color.green_checkbox))
            holder.progressBar.progressDrawable = ContextCompat.getDrawable(context, R.drawable.circular_progress_green)
        } else {
            holder.statusChip.text = "Unachieved"
            holder.statusChip.background = ContextCompat.getDrawable(context, R.drawable.chip_background_unachieved)
            holder.statusChip.setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
            holder.progressBar.progressDrawable = ContextCompat.getDrawable(context, R.drawable.circular_progress_gray)
        }
    }

    override fun getItemCount() = habits.size
}