
package com.sheild.safety.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.sheild.safety.data.model.EmergencyContact
import kotlinx.coroutines.flow.Flow

@Dao
abstract class ContactDao {

    @Query("SELECT * FROM emergency_contacts ORDER BY priority ASC")
    abstract fun getAllContacts(): Flow<List<EmergencyContact>>

    @Query("SELECT COUNT(*) FROM emergency_contacts")
    abstract suspend fun getContactCount(): Int

    @Insert(onConflict = OnConflictStrategy.ABORT)
    abstract suspend fun insertContact(
        contact: EmergencyContact
    ): Long

    @Update
    abstract suspend fun updateContact(
        contact: EmergencyContact
    )

    @Delete
    abstract suspend fun deleteContact(
        contact: EmergencyContact
    )

    @Transaction
    open suspend fun addContact(
        contact: EmergencyContact
    ): Boolean {
        if (getContactCount() >= 3) {
            return false
        }

        insertContact(contact)
        return true
    }
}
