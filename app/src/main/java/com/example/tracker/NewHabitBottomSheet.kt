package com.example.newtracker
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
// Make sure to import R and HabitCreatedDialogFragment

class NewHabitBottomSheet : BottomSheetDialogFragment() {

    private var onHabitCreated: ((Habit) -> Unit)? = null

    companion object {
        fun newInstance(onHabitCreated: (Habit) -> Unit): NewHabitBottomSheet {
            return NewHabitBottomSheet().apply {
                this.onHabitCreated = onHabitCreated
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.bottom_sheet_new_habit, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Find views
        val habitNameEditText = view.findViewById<EditText>(R.id.et_habit_name)
        val periodDropdown = view.findViewById<AutoCompleteTextView>(R.id.dropdown_period)
        val habitTypeDropdown = view.findViewById<AutoCompleteTextView>(R.id.dropdown_habit_type)
        val closeButton = view.findViewById<ImageView>(R.id.iv_close)
        val createButton = view.findViewById<Button>(R.id.btn_create_new)

        // Setup dropdowns
        val periodItems = listOf("1 Month (30 Days)", "2 Weeks (14 Days)", "1 Week (7 Days)")
        val periodAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, periodItems)
        periodDropdown.setAdapter(periodAdapter)

        val habitTypeItems = listOf("Everyday", "Weekdays", "Weekends")
        val habitTypeAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, habitTypeItems)
        habitTypeDropdown.setAdapter(habitTypeAdapter)

        // Setup button listeners
        closeButton.setOnClickListener {
            dismiss()
        }

        createButton.setOnClickListener {
            val habitName = habitNameEditText.text.toString().trim()
            val period = periodDropdown.text.toString()
            val habitType = habitTypeDropdown.text.toString()

            if (habitName.isNotEmpty()) {
                // Create a new Habit object
                val newHabit = Habit(
                    name = habitName,
                    isCompleted = false
                )

                // Call the callback with the new habit
                onHabitCreated?.invoke(newHabit)

                // Show the "Done!" confirmation dialog
                val confirmationDialog = HabitCreatedDialogFragment()
                confirmationDialog.show(parentFragmentManager, "HabitCreatedDialog")

                // Close this bottom sheet
                dismiss()
            } else {
                Toast.makeText(context, "Habit name cannot be empty", Toast.LENGTH_SHORT).show()
            }
        }
    }
}