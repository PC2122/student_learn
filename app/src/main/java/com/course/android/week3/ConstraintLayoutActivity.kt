package com.course.android.week3

import android.os.Bundle
import com.course.android.BaseActivity
import com.course.android.databinding.ActivityConstraintLayoutBinding

class ConstraintLayoutActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityConstraintLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "ConstraintLayout"
    }
}
