package com.example.contactvault.repository

import com.example.contactvault.data.dao.ContactDao
import com.example.contactvault.data.entity.Contact
import kotlinx.coroutines.flow.Flow

class ContactRepository(
    private val dao: ContactDao
) {
    fun getAllContacts(): Flow<List<Contact>> = dao.getAllContacts()

    fun searchContacts(query: String): Flow<List<Contact>> = dao.searchContacts(query)

    suspend fun insert(contact: Contact) = dao.insert(contact)

    suspend fun update(contact: Contact) = dao.update(contact)

    suspend fun delete(contact: Contact) = dao.delete(contact)
}
