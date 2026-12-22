
package com.sheild.safety.data.repository

import com.sheild.safety.data.dao.AlertDao
import com.sheild.safety.data.model.EmergencyAlert
import kotlinx.coroutines.flow.Flow

class AlertRepository(
    private val alertDao: AlertDao
) {

    val allAlerts: Flow<List<EmergencyAlert>> =
        alertDao.getAllAlerts()

    suspend fun saveAlert(alert: EmergencyAlert): Long {
        return alertDao.insertAlert(alert)
    }

    suspend fun updateStatus(
        alertId: Int,
        status: String
    ) {
        alertDao.updateAlertStatus(alertId, status)
    }
}
