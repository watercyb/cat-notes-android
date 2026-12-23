package com.blueberryjoy.notes.sqlite

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PageDao {
    @Insert
    suspend fun insert(note: SQLNote): Long

    @Query("SELECT * FROM notes")
    suspend fun getAllNotes(): List<SQLNote>

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun deleteNote(id: Int)

    @Query("UPDATE notes SET mongoId = :mongoId WHERE id = :id")
    suspend fun updateMongoId(id: Int, mongoId: String)

    @Query("UPDATE notes SET idx = :idx WHERE id = :id")
    suspend fun updateIdx(id: Int, idx: Int)

    @Query("UPDATE notes SET removeTime = :removeTime, mongoId = :mongoId, isRemovedFromServer = :isRemovedFromServer WHERE id = :id")
    suspend fun updateRemoval(
        id: Int,
        mongoId: String,
        removeTime: Long,
        isRemovedFromServer: Boolean
    )

    @Query("UPDATE notes SET userId = :userId WHERE id = :id")
    suspend fun updateUserId(id: Int, userId: String)

    @Query("UPDATE notes SET title = :title, content = :content, mongoId = :mongoId, version = :version, idx = :idx WHERE id = :id")
    suspend fun updateNote(
        id: Int,
        title: String,
        content: String,
        mongoId: String,
        version: Int,
        idx: Int
    )
}
