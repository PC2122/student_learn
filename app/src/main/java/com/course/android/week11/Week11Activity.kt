package com.course.android.week11

import android.graphics.Color
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.course.android.BaseActivity
import androidx.lifecycle.ViewModelProvider
import com.course.android.databinding.ActivityWeek11Binding

/**
 * WEEK 11: Data Storage with Room Database
 *
 * Architecture used:
 *  View (Activity) → ViewModel → DAO → Room → SQLite
 *
 * Notes persist across app restarts!
 */
class Week11Activity : BaseActivity() {

    private lateinit var binding: ActivityWeek11Binding
    private lateinit var viewModel: NoteViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWeek11Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Week 11 - Room DB"

        // Get database and DAO
        val dao = NoteDatabase.getDatabase(this).noteDao()

        // Create ViewModel using custom factory (because ViewModel needs dao)
        val factory = NoteViewModelFactory(dao)
        viewModel = ViewModelProvider(this, factory)[NoteViewModel::class.java]

        // Observe all notes from the database (LiveData auto-updates UI!)
        viewModel.allNotes.observe(this) { notes ->
            displayNotes(notes)
        }

        binding.btnAddNote.setOnClickListener {
            val title = binding.etNoteTitle.text.toString().trim()
            val content = binding.etNoteContent.text.toString().trim()

            if (title.isEmpty()) {
                Toast.makeText(this, "Please enter a title!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.addNote(title, content)
            binding.etNoteTitle.setText("")
            binding.etNoteContent.setText("")
            Toast.makeText(this, "Note saved! ✅", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Dynamically display notes in the scrollable container.
     * Tap a note card to delete it.
     */
    private fun displayNotes(notes: List<Note>) {
        binding.notesContainer.removeAllViews()

        if (notes.isEmpty()) {
            val emptyView = TextView(this).apply {
                text = "No notes yet. Add one above!"
                textSize = 14f
                setTextColor(Color.GRAY)
                setPadding(12, 12, 12, 12)
            }
            binding.notesContainer.addView(emptyView)
            return
        }

        for (note in notes) {
            val noteView = TextView(this).apply {
                text = "📝 ${note.title}\n${note.content}"
                textSize = 14f
                setTextColor(Color.parseColor("#333333"))
                setBackgroundColor(Color.WHITE)
                setPadding(16, 12, 16, 12)
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.setMargins(0, 0, 0, 8)
                layoutParams = params

                // Tap to delete
                setOnClickListener {
                    viewModel.deleteNote(note)
                    Toast.makeText(context, "Note deleted! 🗑️", Toast.LENGTH_SHORT).show()
                }
            }
            binding.notesContainer.addView(noteView)
        }
    }
}
