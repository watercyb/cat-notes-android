package com.blueberryjoy.notes.sqlite

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
class SQLNote(
    @JvmField @ColumnInfo(defaultValue = "") val title: String,
    @JvmField @ColumnInfo(defaultValue = "") val content: String,
    @JvmField @ColumnInfo(defaultValue = "") val mongoId: String,
    @JvmField val version: Int,
    @JvmField val idx: Int,
    @JvmField @ColumnInfo(defaultValue = "0") val removeTime: Long,
    @JvmField @ColumnInfo(defaultValue = "0") val isRemovedFromServer: Boolean,
    @JvmField @ColumnInfo(defaultValue = "") val userId: String,
    @JvmField @ColumnInfo(defaultValue = "0") val isEncrypted: Boolean
) {
    @JvmField
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0

    override fun toString(): String =
        "id: $id title: $title mongoId: $mongoId isEncrypted: $isEncrypted version: $version " +
            "removeTime: $removeTime isRemovedFromServer: $isRemovedFromServer userId: $userId " +
            "content: $content idx: $idx"
}
