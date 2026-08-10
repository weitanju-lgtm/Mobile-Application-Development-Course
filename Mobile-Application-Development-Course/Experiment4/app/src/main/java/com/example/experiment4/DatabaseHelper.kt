package com.example.experiment4

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "experiment4.db"
        private const val DATABASE_VERSION = 3

        private const val TABLE_STATE = "state"
        private const val COLUMN_ID = "_id"
        private const val COLUMN_MUSIC_NAME = "music_name"
        private const val COLUMN_PROGRESS = "progress"
        private const val COLUMN_TIME = "time"
        private const val COLUMN_DURATION = "duration"
        private const val COLUMN_FILE_URI = "file_uri"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_STATE (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_MUSIC_NAME TEXT NOT NULL,
                $COLUMN_PROGRESS INTEGER NOT NULL,
                $COLUMN_TIME TEXT NOT NULL,
                $COLUMN_DURATION INTEGER DEFAULT 0,
                $COLUMN_FILE_URI TEXT
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        if (oldVersion < 2) {
            val addDurationColumn = "ALTER TABLE $TABLE_STATE ADD COLUMN $COLUMN_DURATION INTEGER DEFAULT 0"
            db.execSQL(addDurationColumn)
        }
        if (oldVersion < 3) {
            val addFileUriColumn = "ALTER TABLE $TABLE_STATE ADD COLUMN $COLUMN_FILE_URI TEXT"
            db.execSQL(addFileUriColumn)
        }
    }

    fun saveMusicState(musicName: String, progress: Int, duration: Int, fileUri: String = "") {
        val db = writableDatabase
        val currentTime = System.currentTimeMillis().toString()
        
        val values = android.content.ContentValues().apply {
            put(COLUMN_MUSIC_NAME, musicName)
            put(COLUMN_PROGRESS, progress)
            put(COLUMN_TIME, currentTime)
            put(COLUMN_DURATION, duration)
            put(COLUMN_FILE_URI, fileUri)
        }
        
        val cursor = db.query(TABLE_STATE, arrayOf(COLUMN_ID), null, null, null, null, null)
        if (cursor.moveToFirst()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
            db.update(TABLE_STATE, values, "$COLUMN_ID = ?", arrayOf(id.toString()))
        } else {
            db.insert(TABLE_STATE, null, values)
        }
        cursor.close()
        db.close()
    }

    fun getMusicState(): MusicState? {
        val db = readableDatabase
        val cursor = db.query(TABLE_STATE, null, null, null, null, null, "$COLUMN_TIME DESC", "1")
        
        if (cursor.moveToFirst()) {
            val musicName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MUSIC_NAME))
            val progress = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PROGRESS))
            val time = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIME))
            val durationIndex = cursor.getColumnIndex(COLUMN_DURATION)
            val duration = if (durationIndex >= 0) cursor.getInt(durationIndex) else 0
            val fileUriIndex = cursor.getColumnIndex(COLUMN_FILE_URI)
            val fileUri = if (fileUriIndex >= 0) cursor.getString(fileUriIndex) else ""
            
            cursor.close()
            db.close()
            return MusicState(musicName, progress, time, duration, fileUri)
        }
        
        cursor.close()
        db.close()
        return null
    }
}

data class MusicState(
    val musicName: String,
    val progress: Int,
    val time: String,
    val duration: Int,
    val fileUri: String = ""
)