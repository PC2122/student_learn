package com.course.android.week13

import android.content.Intent
import android.os.Bundle
import com.course.android.BaseActivity
import com.course.android.HomeMenuActivity
import com.course.android.databinding.ActivityWeek13Binding

/**
 * WEEK 13: Submission / Review
 * Displays a checklist of all topics learned.
 */
class Week13Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek13Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek13Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 13 - Review"

        binding.btnBackToHome.setOnClickListener {
            val intent = Intent(this, HomeMenuActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }
    }
}
