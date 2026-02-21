package com.course.android

import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity

/**
 * BaseActivity - Parent class for all week activities.
 * Automatically adds a back (↑) button to the AppBar on every screen.
 *
 * All week activities extend this instead of AppCompatActivity.
 */
open class BaseActivity : AppCompatActivity() {

    override fun onPostCreate(savedInstanceState: android.os.Bundle?) {
        super.onPostCreate(savedInstanceState)
        // Enable the Up/Back arrow in the ActionBar after layout is set
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    // Handle the back arrow tap → go back to previous screen
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish() // Same as pressing the device back button
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
