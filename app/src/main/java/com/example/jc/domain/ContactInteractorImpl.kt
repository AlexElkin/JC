package com.example.jc.domain

import com.example.jc.data.Contact
import com.example.jc.data.ContactRepository
import kotlinx.coroutines.flow.Flow

class ContactInteractorImpl(
    private val contactRepository: ContactRepository
): ContactInteractor {
    override suspend fun insertContact(contact: Contact) {
        contactRepository.insertContact(contact)
    }

    override suspend fun deleteContact(ids: List<Int>) {
        contactRepository.deleteContact(ids)
    }

    override fun getContacts(): Flow<List<Contact>> {
        return contactRepository.getContacts()
    }

    override fun getContacts(ids: List<Long>): Flow<List<Contact>> {
        return contactRepository.getContacts(ids)
    }

    override fun getIdsForPhoneAndAddress(
        phone: Int,
        address: Int
    ): Flow<List<Int>> {
        return contactRepository.getIdsForPhoneAndAddress(phone,address)
    }

    override suspend fun updateContactFavoriteStatus(contactId: Long, isFavorite: Boolean) {
        contactRepository.updateContactFavoriteStatus(contactId, isFavorite)
    }


}