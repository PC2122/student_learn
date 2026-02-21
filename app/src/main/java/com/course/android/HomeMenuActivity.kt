package com.course.android

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.course.android.databinding.ActivityHomeMenuBinding
import com.course.android.week1.Week1Activity
import com.course.android.week2.Week2Activity
import com.course.android.week3.Week3Activity
import com.course.android.week4.Week4Activity
import com.course.android.week5.Week5Activity
import com.course.android.week6.Week6Activity
import com.course.android.week7.Week7Activity
import com.course.android.week8.Week8Activity
import com.course.android.week9.Week9Activity
import com.course.android.week10.Week10Activity
import com.course.android.week11.Week11Activity
import com.course.android.week12.Week12Activity
import com.course.android.week13.Week13Activity
import com.course.android.week14.Week14Activity

/**
 * HomeMenuActivity - The launcher screen of the Android Course app.
 * Students tap a week button to open that week's lesson.
 */
class HomeMenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Android Course"

        // Navigate to each week on button click
        binding.btnWeek1.setOnClickListener {
            startActivity(Intent(this, Week1Activity::class.java))
        }
        binding.btnWeek2.setOnClickListener {
            startActivity(Intent(this, Week2Activity::class.java))
        }
        binding.btnWeek3.setOnClickListener {
            startActivity(Intent(this, Week3Activity::class.java))
        }
        binding.btnWeek4.setOnClickListener {
            startActivity(Intent(this, Week4Activity::class.java))
        }
        binding.btnWeek5.setOnClickListener {
            startActivity(Intent(this, Week5Activity::class.java))
        }
        binding.btnWeek6.setOnClickListener {
            startActivity(Intent(this, Week6Activity::class.java))
        }
        binding.btnWeek7.setOnClickListener {
            startActivity(Intent(this, Week7Activity::class.java))
        }
        binding.btnWeek8.setOnClickListener {
            startActivity(Intent(this, Week8Activity::class.java))
        }
        binding.btnWeek9.setOnClickListener {
            startActivity(Intent(this, Week9Activity::class.java))
        }
        binding.btnWeek10.setOnClickListener {
            startActivity(Intent(this, Week10Activity::class.java))
        }
        binding.btnWeek11.setOnClickListener {
            startActivity(Intent(this, Week11Activity::class.java))
        }
        binding.btnWeek12.setOnClickListener {
            startActivity(Intent(this, Week12Activity::class.java))
        }
        binding.btnWeek13.setOnClickListener {
            startActivity(Intent(this, Week13Activity::class.java))
        }
        binding.btnWeek14.setOnClickListener {
            startActivity(Intent(this, Week14Activity::class.java))
        }
    }
}
