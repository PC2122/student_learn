package com.course.android.week8

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import com.course.android.BaseActivity
import com.course.android.databinding.ActivityWeek8Binding

/**
 * WEEK 8: MVVM Architecture - View Layer
 *
 * The View (Activity) should:
 * ✅ Observe LiveData from ViewModel
 * ✅ Pass user input to ViewModel
 * ✅ Display the result
 * ❌ NOT contain business logic or data access
 */
class Week8Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek8Binding
    private val viewModel: UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek8Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 8 - MVVM"

        // Observe the user profile display text
        viewModel.userDisplay.observe(this) { text ->
            binding.tvUserProfile.text = text
        }

        // Observe error messages
        viewModel.errorMessage.observe(this) { error ->
            if (error.isNotEmpty()) {
                Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
            }
        }

        // On button click, pass input to ViewModel (not process it here)
        binding.btnSaveUser.setOnClickListener {
            viewModel.saveUser(
                firstName = binding.etFirstName.text.toString(),
                lastName  = binding.etLastName.text.toString(),
                ageText   = binding.etAge.text.toString()
            )
        }
    }
}
