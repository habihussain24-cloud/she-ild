
package com.sheild.safety.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.sheild.safety.data.dao.AlertDao
import com.sheild.safety.data.dao.ContactDao
import com.sheild.safety.data.model.EmergencyAlert
import com.sheild.safety.data.model.EmergencyContact

@Database(
    entities = [EmergencyContact::class, EmergencyAlert::class],
    version = 2,
    exportSchema = false
)
abstract class SheildDatabase : RoomDatabase() {

    abstract fun contactDao(): ContactDao
    abstract fun alertDao(): AlertDao

    companion object {

        @Volatile
        private var INSTANCE: SheildDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `emergency_alerts` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `timestamp` INTEGER NOT NULL,
                        `latitude` REAL,
                        `longitude` REAL,
                        `message` TEXT NOT NULL,
                        `status` TEXT NOT NULL,
                        `recipientCount` INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        fun getDatabase(context: Context): SheildDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SheildDatabase::class.java,
                    "sheild_database"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
