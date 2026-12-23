package com.blueberryjoy.notes.sqlite

import androidx.room.Room
import com.blueberryjoy.notes.App
import com.blueberryjoy.notes.utils.Message
import com.blueberryjoy.notes.utils.RecyclerViewItem
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object SQLite {
    private val db: AppDatabase =
        Room.databaseBuilder(App.getInstance(), AppDatabase::class.java, "app_db").addMigrations(
            AppDatabase.MIGRATION_1_2, AppDatabase.MIGRATION_2_3, AppDatabase.MIGRATION_3_4
        ).build()

    @JvmStatic
    suspend fun initialize(): List<SQLNote> {
        return try {
            db.pageDao().getAllNotes()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Message.debug("Error at SQLite initialize: $e")
            emptyList()
        }
    }

    @JvmStatic
    suspend fun saveMongoId(note: RecyclerViewItem) {
        db.pageDao().updateMongoId(note.id, note.mongoId)
    }

    @JvmStatic
    fun saveIndexes(a: RecyclerViewItem, b: RecyclerViewItem) {
        CoroutineScope(Dispatchers.IO).launch {
            db.pageDao().updateIdx(a.id, a.idx)
            db.pageDao().updateIdx(b.id, b.idx)
        }
    }

    @JvmStatic
    suspend fun saveRemoval(note: RecyclerViewItem) {
        db.pageDao().updateRemoval(
            note.id, note.mongoId, note.removeTime, note.isRemovedFromServer
        )
    }

    @JvmStatic
    suspend fun saveNote(note: RecyclerViewItem) {
        db.pageDao().updateNote(
            note.id, note.title, note.content, note.mongoId, note.version, note.idx
        )
    }

    @JvmStatic
    suspend fun saveUserId(note: RecyclerViewItem) {
        db.pageDao().updateUserId(note.id, note.userId)
    }

    @JvmStatic
    suspend fun create(
        title: String,
        content: String,
        mongoId: String,
        version: Int,
        idx: Int,
        removeTime: Int,
        isRemovedFromServer: Boolean,
        userId: String,
        isEncrypted: Boolean
    ): SQLNote {
        val note = SQLNote(
            title,
            content,
            mongoId,
            version,
            idx,
            removeTime.toLong(),
            isRemovedFromServer,
            userId,
            isEncrypted
        )
        try {
            val id = db.pageDao().insert(note)
            note.id = id.toInt()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Message.debug("Error at SQLite create: $e")
        }
        return note
    }

    @JvmStatic
    suspend fun delete(note: RecyclerViewItem) {
        db.pageDao().deleteNote(note.id)
    }
}
