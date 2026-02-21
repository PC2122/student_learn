package com.course.android.week3

import android.os.Bundle
import com.course.android.BaseActivity
import com.course.android.databinding.ActivityRelativeLayoutBinding

class RelativeLayoutActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityRelativeLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "RelativeLayout"
    }
}
