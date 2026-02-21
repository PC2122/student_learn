package com.course.android.week11

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * WEEK 11: Room Database - Entity (Table)
 *
 * @Entity  → marks this class as a database table
 * @PrimaryKey → makes 'id' the unique identifier
 * autoGenerate = true → Room will auto-assign IDs (1, 2, 3, ...)
 *
 * This will create a table called "notes" with columns: id, title, content
 */
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String
)
