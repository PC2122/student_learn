package com.course.android.week11

import androidx.lifecycle.LiveData
import androidx.room.*

/**
 * WEEK 11: Room Database - DAO (Data Access Object)
 *
 * DAO defines the SQL operations as Kotlin functions.
 * Room generates the SQL implementation automatically!
 *
 * Annotations:
 * @Dao     → marks this as a DAO interface
 * @Insert  → generates INSERT SQL
 * @Delete  → generates DELETE SQL
 * @Query   → lets you write custom SQL
 */
@Dao
interface NoteDao {

    // Insert a new note into the database
    @Insert
    suspend fun insertNote(note: Note)

    // Delete a note from the database
    @Delete
    suspend fun deleteNote(note: Note)

    // Get ALL notes, ordered by id descending (newest first)
    // Returns LiveData so the UI auto-updates when notes change!
    @Query("SELECT * FROM notes ORDER BY id DESC")
    fun getAllNotes(): LiveData<List<Note>>
}
