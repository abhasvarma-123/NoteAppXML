package com.example.noteappxml

import android.content.Context
import androidx.room.*

@Database(entities = [Note::class], version = 1)
abstract class NoteDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao

    companion object {
        private var instance: NoteDatabase? = null
        fun getInstance(context: Context): NoteDatabase {
            if (instance == null) {
                instance = Room.databaseBuilder(
                    context.applicationContext,
                    NoteDatabase::class.java, "note_db"
                ).allowMainThreadQueries() // Stops main-thread crashes
                    .fallbackToDestructiveMigration()
                    .build()
            }
            return instance!!
        }
    }
}