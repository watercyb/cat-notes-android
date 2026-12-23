package com.blueberryjoy.notes.sqlite

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [SQLNote::class], version = 4)
abstract class AppDatabase : RoomDatabase() {
    abstract fun pageDao(): PageDao

    companion object {
        @JvmField
        val MIGRATION_1_2: Migration = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE notes ADD COLUMN removeTime INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE notes ADD COLUMN isRemovedFromServer INTEGER NOT NULL DEFAULT 0")
            }
        }

        @JvmField
        val MIGRATION_2_3: Migration = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE notes ADD COLUMN userId TEXT NOT NULL DEFAULT ''")
            }
        }

        @JvmField
        val MIGRATION_3_4: Migration = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE notes ADD COLUMN isEncrypted INTEGER NOT NULL DEFAULT 0")
                db.execSQL(
                    "CREATE TABLE notes_new (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "title TEXT NOT NULL DEFAULT '', " +
                        "content TEXT NOT NULL DEFAULT '', " +
                        "mongoId TEXT NOT NULL DEFAULT '', " +
                        "version INTEGER NOT NULL, " +
                        "idx INTEGER NOT NULL, " +
                        "removeTime INTEGER NOT NULL DEFAULT 0, " +
                        "isRemovedFromServer INTEGER NOT NULL DEFAULT 0, " +
                        "userId TEXT NOT NULL DEFAULT '', " +
                        "isEncrypted INTEGER NOT NULL DEFAULT 0" +
                        ")"
                )
                db.execSQL(
                    "INSERT INTO notes_new (" +
                        "id, title, content, mongoId, version, idx, removeTime, isRemovedFromServer, userId, isEncrypted) " +
                        "SELECT id, COALESCE(title, ''), COALESCE(content, ''), COALESCE(mongoId, ''), " +
                        "version, idx, COALESCE(removeTime, 0), COALESCE(isRemovedFromServer, 0), " +
                        "COALESCE(userId, ''), COALESCE(isEncrypted, 0) FROM notes"
                )
                db.execSQL("DROP TABLE notes")
                db.execSQL("ALTER TABLE notes_new RENAME TO notes")
            }
        }
    }
}
