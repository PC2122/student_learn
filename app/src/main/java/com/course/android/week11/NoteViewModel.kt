package com.course.android.week11

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

/**
 * WEEK 11: NoteViewModel
 * Connects the UI to the Room Database through NoteDao.
 */
class NoteViewModel(private val dao: NoteDao) : ViewModel() {

    // LiveData from Room — auto-updates when DB changes
    val allNotes: LiveData<List<Note>> = dao.getAllNotes()

    fun addNote(title: String, content: String) {
        viewModelScope.launch {
            dao.insertNote(Note(title = title, content = content))
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            dao.deleteNote(note)
        }
    }
}
