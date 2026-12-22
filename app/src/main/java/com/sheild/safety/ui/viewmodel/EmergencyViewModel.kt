package com.sheild.safety.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sheild.safety.data.model.EmergencyAlert
import com.sheild.safety.data.repository.AlertRepository
import com.sheild.safety.data.repository.ContactRepository
import com.sheild.safety.data.sms.SmsAlertService
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class EmergencyViewModel(
    private val alertRepository: AlertRepository,
    private val contactRepository: ContactRepository,
    private val smsAlertService: SmsAlertService
) : ViewModel() {

    val alerts = alertRepository.allAlerts.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun prepareEmergencyAlert(
        latitude: Double?,
        longitude: Double?,
        onResult: (String) -> Unit
    ) {
        viewModelScope.launch {
            var alertId: Long? = null

            try {
                val contacts = contactRepository.allContacts.first().take(3)

                if (contacts.isEmpty()) {
                    onResult("No emergency contacts found. Please add a contact.")
                    return@launch
                }

                val message = buildString {
                    appendLine("EMERGENCY ALERT - SHE-ILD")
                    appendLine()
                    appendLine("I may be in danger and need assistance.")
                    appendLine("Please try to contact me immediately.")
                    appendLine()

                    if (latitude != null && longitude != null) {
                        appendLine("My current location:")
                        appendLine("https://www.google.com/maps?q=$latitude,$longitude")
                    } else {
                        appendLine("My current location is unavailable.")
                    }

                    appendLine()
                    append("This is an automated safety alert.")
                }

                alertId = alertRepository.saveAlert(
                    EmergencyAlert(
                        latitude = latitude,
                        longitude = longitude,
                        message = message,
                        status = "SENDING",
                        recipientCount = contacts.size
                    )
                ).toLong()

                var acceptedCount = 0
                var failedCount = 0

                contacts.forEach { contact ->
                    val accepted = smsAlertService.sendAlert(
                        contact.phoneNumber,
                        message
                    )

                    if (accepted) {
                        acceptedCount++
                    } else {
                        failedCount++
                    }
                }

                val finalStatus = when {
                    acceptedCount == 0 -> "FAILED"
                    failedCount == 0 -> "SUBMITTED"
                    else -> "PARTIAL"
                }

                alertRepository.updateStatus(
                    alertId!!.toInt(),
                    finalStatus
                )

                onResult(
                    "Emergency SMS process completed.\n\n" +
                            "Accepted: $acceptedCount\n" +
                            "Failed: $failedCount\n\n" +
                            "SMS delivery is not confirmed."
                )

            } catch (exception: Exception) {
                try {
                    alertId?.let {
                        alertRepository.updateStatus(it.toInt(), "FAILED")
                    }
                } catch (_: Exception) {
                    // Preserve the original failure.
                }

                onResult("Unable to process emergency alert.")
            }
        }
    }
}
