
package com.sheild.safety.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sheild.safety.data.repository.AlertRepository
import com.sheild.safety.data.repository.ContactRepository
import com.sheild.safety.data.sms.SmsAlertService

class EmergencyViewModelFactory(
    private val alertRepository: AlertRepository,
    private val contactRepository: ContactRepository,
    private val smsAlertService: SmsAlertService
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(EmergencyViewModel::class.java)) {
            return EmergencyViewModel(
                alertRepository,
                contactRepository,
                smsAlertService
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}
