package com.example.jc.domain

import com.example.jc.data.Contact
import kotlinx.coroutines.flow.Flow

interface ContactInteractor {
    suspend fun insertContact(contact: Contact)
    suspend fun deleteContact(ids: List<Int>)
    fun getContacts(): Flow<List<Contact>>
    fun getContacts(ids: List<Long>): Flow<List<Contact>>
    fun getIdsForPhoneAndAddress(phone: Int,address: Int) : Flow<List<Int>>
    suspend fun updateContactFavoriteStatus(contactId: Long, isFavorite: Boolean)
}