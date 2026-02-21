package com.course.android.week3

import android.content.Intent
import android.os.Bundle
import com.course.android.BaseActivity
import com.course.android.databinding.ActivityWeek3Binding

/**
 * WEEK 3: Layouts
 * This activity is the chooser screen - lets students pick a layout type to see
 */
class Week3Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek3Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek3Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 3 - Layouts"

        binding.btnLinear.setOnClickListener {
            startActivity(Intent(this, LinearLayoutActivity::class.java))
        }
        binding.btnConstraint.setOnClickListener {
            startActivity(Intent(this, ConstraintLayoutActivity::class.java))
        }
        binding.btnRelative.setOnClickListener {
            startActivity(Intent(this, RelativeLayoutActivity::class.java))
        }
    }
}
