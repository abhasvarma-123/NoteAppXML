package com.example.noteappxml
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val dao = NoteDatabase.getInstance(this).noteDao()

        val editId = findViewById<EditText>(R.id.edit_id)
        val editNote = findViewById<EditText>(R.id.edit_note)
        val btnAdd = findViewById<Button>(R.id.btn_add)
        val btnUpdate = findViewById<Button>(R.id.btn_update)
        val btnDelete = findViewById<Button>(R.id.btn_delete)
        val display = findViewById<TextView>(R.id.txt_display)

        // 1. DISPLAY WITH IDs (So user knows which ID to type)
        dao.getAllNotes().observe(this) { notes ->
            display.text = notes.joinToString("\n") { "ID: ${it.id} - ${it.title}" }
        }

        // 2. ADD (Standard)
        btnAdd.setOnClickListener {
            val title = editNote.text.toString()
            if (title.isNotEmpty()) {
                Thread { dao.insert(Note(title = title)) }.start()
                editNote.text.clear()
            }
        }

        // 3. UPDATE BY ID
        btnUpdate.setOnClickListener {
            val idStr = editId.text.toString()
            val newTitle = editNote.text.toString()
            if (idStr.isNotEmpty() && newTitle.isNotEmpty()) {
                Thread {
                    // Just create a Note with the typed ID and new title
                    dao.update(Note(id = idStr.toInt(), title = newTitle))
                }.start()
                editId.text.clear()
                editNote.text.clear()
            }
        }

        // 4. DELETE BY ID
        btnDelete.setOnClickListener {
            val idStr = editId.text.toString()
            if (idStr.isNotEmpty()) {
                Thread {
                    // Create a "dummy" note with just the ID to delete it
                    dao.delete(Note(id = idStr.toInt(), title = ""))
                }.start()
                editId.text.clear()
            }
        }
    }
}