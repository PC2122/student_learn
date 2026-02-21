package com.course.android.week14

import android.os.Bundle
import com.course.android.BaseActivity
import com.course.android.databinding.ActivityWeek14Binding

/**
 * WEEK 14: Wrap Up and Open Discussion
 * Shows resources, key learnings, and next steps.
 */
class Week14Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek14Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek14Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 14 - Wrap Up 🎓"
    }
}
