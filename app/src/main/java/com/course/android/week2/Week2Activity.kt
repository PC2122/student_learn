package com.course.android.week2

import android.os.Bundle
import android.util.Log
import com.course.android.BaseActivity
import com.course.android.databinding.ActivityWeek2Binding

/**
 * WEEK 2: Activity Lifecycle Management
 *
 * What you learn:
 * - The 7 lifecycle methods every Android Activity has
 * - When each method is called
 * - How to save/restore state (savedInstanceState)
 *
 * A good analogy: Think of your phone app like a stage play.
 * - onCreate  → Stage is being set up (curtains down)
 * - onStart   → Audience enters (app visible)
 * - onResume  → Play begins (app fully interactive)
 * - onPause   → Intermission (another app appears briefly)
 * - onStop    → Play done, audience leaves (app in background)
 * - onDestroy → Stage dismantled (app closed)
 */
class Week2Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek2Binding
    private val TAG = "Week2Lifecycle"
    
    // We build this log string to show on screen
    private var logText = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek2Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 2 - Lifecycle"

        // Restore log if screen rotated (config change)
        if (savedInstanceState != null) {
            logText = savedInstanceState.getString("log", "") ?: ""
        }

        addLog("onCreate() ➤ Activity is being created")

        binding.btnClearLog.setOnClickListener {
            logText = ""
            binding.tvLifecycleLog.text = "[Log cleared]\n"
        }
    }

    // Called when Activity becomes visible
    override fun onStart() {
        super.onStart()
        addLog("onStart()  ➤ Activity is now visible")
        Log.d(TAG, "onStart called")
    }

    // Called when Activity is ready for user interaction
    override fun onResume() {
        super.onResume()
        addLog("onResume() ➤ Activity is in foreground")
        Log.d(TAG, "onResume called")
    }

    // Called when Activity loses focus (another app/dialog appears)
    override fun onPause() {
        super.onPause()
        addLog("onPause()  ➤ Activity is partially hidden")
        Log.d(TAG, "onPause called")
    }

    // Called when Activity is no longer visible
    override fun onStop() {
        super.onStop()
        addLog("onStop()   ➤ Activity is hidden/in background")
        Log.d(TAG, "onStop called")
    }

    // Called when Activity is coming back from stopped state
    override fun onRestart() {
        super.onRestart()
        addLog("onRestart() ➤ Activity is coming back")
        Log.d(TAG, "onRestart called")
    }

    // Called when Activity is being destroyed (last lifecycle call)
    override fun onDestroy() {
        super.onDestroy()
        addLog("onDestroy() ➤ Activity is destroyed")
        Log.d(TAG, "onDestroy called")
    }

    // Save log text so it survives screen rotation
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("log", logText)
    }

    // Helper: add a line to the log and update the TextView
    private fun addLog(message: String) {
        logText += "→ $message\n"
        binding.tvLifecycleLog.text = logText
    }
}
