package com.course.android.week1

import android.os.Bundle
import android.widget.Toast
import com.course.android.BaseActivity
import com.course.android.databinding.ActivityWeek1Binding

/**
 * WEEK 1: Introduction to Android Development
 *
 * What you learn:
 * - How an Activity works (entry point of a screen)
 * - How to connect XML views using ViewBinding
 * - How to handle button clicks
 * - How to show a Toast message
 */
class Week1Activity : BaseActivity() {

    // ViewBinding lets us access XML views by name (no more findViewById!)
    private lateinit var binding: ActivityWeek1Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Step 1: Inflate the XML layout using ViewBinding
        binding = ActivityWeek1Binding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Week 1 - Introduction"

        // Step 2: Set a click listener on the button
        binding.btnSayHello.setOnClickListener {

            // Step 3: Read the text from the EditText
            val name = binding.etName.text.toString().trim()

            if (name.isEmpty()) {
                // Show a Toast if name is empty
                Toast.makeText(this, "Please enter your name!", Toast.LENGTH_SHORT).show()
            } else {
                // Step 4: Update the TextView with a greeting
                binding.tvResult.text = "Hello, $name! 👋\nWelcome to Android Development!"

                // Also show a Toast (popup message)
                Toast.makeText(this, "Welcome, $name!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
