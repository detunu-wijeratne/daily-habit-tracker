package com.example.newtracker
// MoodAdapter.kt
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*
class MoodAdapter(private val moodEntries: List<MoodEntry>) :
    RecyclerView.Adapter<MoodAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val emoji: ImageView = view.findViewById(R.id.iv_mood_emoji)
        val moodName: TextView = view.findViewById(R.id.tv_mood_name)
        val timestamp: TextView = view.findViewById(R.id.tv_mood_timestamp)
        val note: TextView = view.findViewById(R.id.tv_mood_note)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mood_entry, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val entry = moodEntries[position]
        holder.emoji.setImageResource(entry.emojiResId)
        holder.moodName.text = entry.moodName

        val sdf = SimpleDateFormat("MMMM d, yyyy", Locale.getDefault())
        holder.timestamp.text = sdf.format(Date(entry.timestamp))

        // Show the note if it exists, otherwise hide the TextView
        if (!entry.note.isNullOrEmpty()) {
            holder.note.visibility = View.VISIBLE
            holder.note.text = entry.note
        } else {
            holder.note.visibility = View.GONE
        }
    }

    override fun getItemCount() = moodEntries.size
}