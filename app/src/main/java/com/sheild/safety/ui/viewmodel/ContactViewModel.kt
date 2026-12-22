
package com.sheild.safety.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sheild.safety.data.model.EmergencyContact
import com.sheild.safety.data.repository.ContactRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ContactViewModel(
    private val repository: ContactRepository
) : ViewModel() {

    val contacts = repository.allContacts.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addContact(
        name: String,
        phoneNumber: String,
        relationship: String,
        priority: Int,
        onResult: (Boolean) -> Unit
    ) {
        viewModelScope.launch {
            val result = repository.addContact(
                EmergencyContact(
                    name = name,
                    phoneNumber = phoneNumber,
                    relationship = relationship,
                    priority = priority
                )
            )

            onResult(result)
        }
    }

    fun deleteContact(contact: EmergencyContact) {
        viewModelScope.launch {
            repository.deleteContact(contact)
        }
    }

    fun updateContact(contact: EmergencyContact) {
        viewModelScope.launch {
            repository.updateContact(contact)
        }
    }
}
