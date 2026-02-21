package com.course.android.week6

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

/**
 * WEEK 6: CounterViewModel
 *
 * ViewModel is a class that holds UI-related data in a lifecycle-conscious way.
 * It survives Activity recreation events (like screen rotation).
 *
 * MutableLiveData → data we can change (internal)
 * LiveData        → data we can only read (exposed to the UI)
 */
class CounterViewModel : ViewModel() {

    // MutableLiveData: stores the count, starts at 0
    // The underscore prefix is a convention: internal writable version
    private val _count = MutableLiveData<Int>(0)

    // LiveData: read-only version exposed to the Activity
    val count: LiveData<Int> = _count

    // Increase the count by 1
    fun increment() {
        _count.value = (_count.value ?: 0) + 1
    }

    // Decrease the count by 1
    fun decrement() {
        _count.value = (_count.value ?: 0) - 1
    }

    // Reset count back to 0
    fun reset() {
        _count.value = 0
    }
}
