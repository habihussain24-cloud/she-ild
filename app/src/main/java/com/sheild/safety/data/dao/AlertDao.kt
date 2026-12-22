
package com.sheild.safety.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.sheild.safety.data.model.EmergencyAlert
import kotlinx.coroutines.flow.Flow

@Dao
interface AlertDao {

    @Insert
    suspend fun insertAlert(alert: EmergencyAlert): Long

    @Query("SELECT * FROM emergency_alerts ORDER BY timestamp DESC")
    fun getAllAlerts(): Flow<List<EmergencyAlert>>

    @Query("UPDATE emergency_alerts SET status = :status WHERE id = :alertId")
    suspend fun updateAlertStatus(alertId: Int, status: String)
}
