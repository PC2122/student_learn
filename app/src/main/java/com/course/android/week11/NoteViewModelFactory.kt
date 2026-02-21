package com.course.android.week11

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

/**
 * WEEK 11: ViewModelFactory
 *
 * We need a custom factory because NoteViewModel requires a NoteDao parameter.
 * Standard by viewModels() doesn't support constructor parameters.
 */
class NoteViewModelFactory(private val dao: NoteDao) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NoteViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NoteViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
