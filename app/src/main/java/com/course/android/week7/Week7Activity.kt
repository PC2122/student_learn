package com.course.android.week7

import android.os.Bundle
import android.view.View
import com.course.android.BaseActivity
import com.course.android.databinding.ActivityWeek7Binding

/**
 * WEEK 7: Midterm Review Quiz
 *
 * A simple 3-question quiz covering Weeks 1-6.
 * Correct answers: Q1=B (Activity), Q2=B (onStart), Q3=C (LiveData)
 */
class Week7Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek7Binding
    private var score = 0

    // Answers: Q1→rbQ1B, Q2→rbQ2B, Q3→rbQ3C
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek7Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 7 - Midterm Review"

        binding.btnSubmit.setOnClickListener {
            score = 0
            val result = StringBuilder()

            // Check Q1 - correct: B (Activity)
            if (binding.rgQ1.checkedRadioButtonId == binding.rbQ1B.id) {
                score++
                result.append("Q1 ✅ Correct! Activity is the entry point.\n\n")
            } else {
                result.append("Q1 ❌ Wrong. Answer: B (Activity)\n\n")
            }

            // Check Q2 - correct: B (onStart)
            if (binding.rgQ2.checkedRadioButtonId == binding.rbQ2B.id) {
                score++
                result.append("Q2 ✅ Correct! onStart() → Activity becomes visible.\n\n")
            } else {
                result.append("Q2 ❌ Wrong. Answer: B (onStart())\n\n")
            }

            // Check Q3 - correct: C (LiveData holds observable data)
            if (binding.rgQ3.checkedRadioButtonId == binding.rbQ3C.id) {
                score++
                result.append("Q3 ✅ Correct! LiveData holds lifecycle-aware observable data.\n\n")
            } else {
                result.append("Q3 ❌ Wrong. Answer: C (Holds lifecycle-aware observable data)\n\n")
            }

            binding.tvScore.text = "Score: $score / 3"
            binding.tvResult.text = result.toString()
            binding.btnRetry.visibility = View.VISIBLE
        }

        binding.btnRetry.setOnClickListener {
            // Reset everything
            binding.rgQ1.clearCheck()
            binding.rgQ2.clearCheck()
            binding.rgQ3.clearCheck()
            binding.tvResult.text = ""
            binding.tvScore.text = "Score: 0 / 3"
            binding.btnRetry.visibility = View.GONE
        }
    }
}
