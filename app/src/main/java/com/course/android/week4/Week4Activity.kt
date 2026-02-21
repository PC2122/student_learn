package com.course.android.week4

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import com.course.android.BaseActivity
import com.course.android.databinding.ActivityWeek4Binding

/**
 * WEEK 4: Intents and Navigation
 *
 * Intent = a message (an action request) sent between components
 *
 * Two types:
 * 1. Explicit Intent → you specify the exact Activity class to open
 * 2. Implicit Intent → you describe what you want (the OS finds the right app)
 */
class Week4Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek4Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek4Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 4 - Intents"

        // EXPLICIT INTENT: open a specific Activity in our app
        binding.btnGoToSecond.setOnClickListener {
            val message = binding.etMessage.text.toString()

            // Create an intent pointing to SecondActivity
            val intent = Intent(this, SecondActivity::class.java)

            // Pass data using putExtra (key-value pair)
            intent.putExtra("KEY_MESSAGE", message)

            startActivity(intent)
        }

        // IMPLICIT INTENT: ask Android to open a browser
        binding.btnOpenBrowser.setOnClickListener {
            val url = "https://developer.android.com"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }

        // IMPLICIT INTENT: open email client
        binding.btnSendEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:student@example.com")
                putExtra(Intent.EXTRA_SUBJECT, "Hello from Android Course!")
                putExtra(Intent.EXTRA_TEXT, "This is a test email.")
            }
            startActivity(Intent.createChooser(intent, "Send Email"))
        }

        // IMPLICIT INTENT: open the dialer
        binding.btnDialPhone.setOnClickListener {
            val phoneNumber = "tel:+1234567890"
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse(phoneNumber))
            startActivity(intent)
        }
    }
}
