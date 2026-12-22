
package com.sheild.safety.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "emergency_alerts")
data class EmergencyAlert(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val timestamp: Long = System.currentTimeMillis(),

    val latitude: Double? = null,

    val longitude: Double? = null,

    val message: String,

    val status: String = "PENDING",

    val recipientCount: Int = 0
)
