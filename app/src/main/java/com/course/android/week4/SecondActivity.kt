package com.course.android.week4

import android.os.Bundle
import com.course.android.BaseActivity
import com.course.android.databinding.ActivitySecondBinding

/**
 * WEEK 4: Second Screen
 * This Activity receives data sent via Intent from Week4Activity.
 */
class SecondActivity : BaseActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Second Screen"

        // Receive the data that was passed with putExtra()
        val message = intent.getStringExtra("KEY_MESSAGE")

        if (message.isNullOrEmpty()) {
            binding.tvReceivedMessage.text = "[No message sent]"
        } else {
            binding.tvReceivedMessage.text = "\"$message\""
        }

        // Go back to the previous Activity
        binding.btnGoBack.setOnClickListener {
            finish() // finish() closes this Activity and returns to the previous one
        }
    }
}
