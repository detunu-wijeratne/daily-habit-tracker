package com.example.newtracker
// YourGoalAdapter.kt
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
// Make sure to import your R file and your Goal data class

class YourGoalAdapter(private val goals: List<Goal>) :
    RecyclerView.Adapter<YourGoalAdapter.ViewHolder>() {

    /**
     * ViewHolder holds the views for each item in the list.
     */
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tv_goal_title)
        val progressBar: ProgressBar = view.findViewById(R.id.pb_goal)
        val progressText: TextView = view.findViewById(R.id.tv_goal_progress_text)
        val frequency: TextView = view.findViewById(R.id.tv_goal_frequency)
    }

    /**
     * Creates new views (invoked by the layout manager).
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_your_goal, parent, false)
        return ViewHolder(view)
    }

    /**
     * Replaces the contents of a view (invoked by the layout manager).
     */
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val goal = goals[position]
        holder.title.text = goal.title
        holder.progressBar.max = goal.target
        holder.progressBar.progress = goal.progress
        holder.progressText.text = "${goal.progress} from ${goal.target} days target"
        holder.frequency.text = goal.frequency
    }

    /**
     * Returns the size of your dataset (invoked by the layout manager).
     */
    override fun getItemCount() = goals.size
}