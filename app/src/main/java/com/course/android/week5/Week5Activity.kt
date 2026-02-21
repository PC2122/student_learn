package com.course.android.week5

import android.os.Bundle
import com.course.android.BaseActivity
import com.course.android.databinding.ActivityWeek5Binding

/**
 * WEEK 5: Fragments
 *
 * What is a Fragment?
 * - A Fragment is a reusable piece of UI that lives inside an Activity
 * - Think of it like a "sub-screen" inside your screen
 * - You can swap fragments without creating a new Activity
 *
 * Key concepts:
 * - FragmentManager: manages which fragment is shown
 * - FragmentTransaction: used to add/replace/remove fragments
 * - FrameLayout: the container where fragments appear
 */
class Week5Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek5Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek5Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 5 - Fragments"

        // Show HomeFragment by default when the Activity first opens
        if (savedInstanceState == null) {
            showFragment(HomeFragment())
        }

        // Tap Home button → show HomeFragment
        binding.btnHome.setOnClickListener {
            showFragment(HomeFragment())
        }

        // Tap Profile button → show ProfileFragment
        binding.btnProfile.setOnClickListener {
            showFragment(ProfileFragment())
        }
    }

    /**
     * Helper function to replace the fragment in the container.
     *
     * supportFragmentManager → the manager that handles fragments
     * beginTransaction()     → start a batch of fragment operations
     * replace()              → swap out the current fragment with the new one
     * commit()               → apply the changes
     */
    private fun showFragment(fragment: androidx.fragment.app.Fragment) {
        supportFragmentManager
            .beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .commit()
    }
}
