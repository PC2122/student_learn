package com.course.android.week11

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * WEEK 11: Room Database class
 *
 * @Database annotation:
 * - entities = list of tables (Note table)
 * - version  = database version (increment when schema changes)
 *
 * Singleton pattern: ensures only ONE database instance exists
 */
@Database(entities = [Note::class], version = 1, exportSchema = false)
abstract class NoteDatabase : RoomDatabase() {

    // Abstract function → Room provides the implementation
    abstract fun noteDao(): NoteDao

    companion object {
        // Volatile: changes are immediately visible to other threads
        @Volatile
        private var INSTANCE: NoteDatabase? = null

        /**
         * Get the singleton database instance.
         * Creates it once, reuses it forever.
         */
        fun getDatabase(context: Context): NoteDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NoteDatabase::class.java,
                    "note_database"  // name of the .db file
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
