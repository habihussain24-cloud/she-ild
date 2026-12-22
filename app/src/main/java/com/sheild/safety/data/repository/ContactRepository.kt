
package com.sheild.safety.data.repository

import com.sheild.safety.data.dao.ContactDao
import com.sheild.safety.data.model.EmergencyContact
import kotlinx.coroutines.flow.Flow

class ContactRepository(
    private val contactDao: ContactDao
) {

    val allContacts: Flow<List<EmergencyContact>> =
        contactDao.getAllContacts()

    suspend fun addContact(
        contact: EmergencyContact
    ): Boolean {
        return contactDao.addContact(contact)
    }

    suspend fun updateContact(
        contact: EmergencyContact
    ) {
        contactDao.updateContact(contact)
    }

    suspend fun deleteContact(
        contact: EmergencyContact
    ) {
        contactDao.deleteContact(contact)
    }
}
