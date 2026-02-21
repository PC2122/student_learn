package com.course.android.week6

import android.os.Bundle
import androidx.activity.viewModels
import com.course.android.BaseActivity
import com.course.android.databinding.ActivityWeek6Binding

/**
 * WEEK 6: ViewModel and LiveData
 *
 * Steps:
 * 1. Create a ViewModel (CounterViewModel)
 * 2. Get an instance using viewModels() delegate
 * 3. Observe LiveData → UI auto-updates when data changes
 */
class Week6Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek6Binding

    // Step 2: Get the ViewModel using the Kotlin delegate viewModels()
    // Android automatically creates and stores the ViewModel for us
    private val viewModel: CounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek6Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 6 - ViewModel"

        // Step 3: Observe the LiveData
        // The lambda runs every time 'count' value changes
        viewModel.count.observe(this) { newCount ->
            binding.tvCounter.text = newCount.toString()
        }

        // Step 4: Call ViewModel methods on button clicks
        binding.btnIncrement.setOnClickListener {
            viewModel.increment()
        }

        binding.btnDecrement.setOnClickListener {
            viewModel.decrement()
        }

        binding.btnReset.setOnClickListener {
            viewModel.reset()
        }
    }
}
