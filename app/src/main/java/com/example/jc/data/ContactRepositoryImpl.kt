package com.example.jc.data

import com.example.jc.data.convertor.ContactDbConvertor
import com.example.jc.data.dao.ContactDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class ContactRepositoryImpl(
    private val contactDao: ContactDao,
    private val contactDbConvertor: ContactDbConvertor,
): ContactRepository {
    override suspend fun insertContact(contact: Contact) {
        contactDao.insertContact(contactDbConvertor.mapToContactEntity(contact))
    }

    override suspend fun deleteContact(ids: List<Int>) {
        contactDao.deleteContactEntity(ids)
    }

    override fun getContacts(): Flow<List<Contact>> = flow {
        val contactEntities = contactDao.getContacts()
        val contacts = contactDbConvertor.mapToContactList(contactEntities)
        emit(contacts)
    }

    override fun getContacts(ids: List<Long>): Flow<List<Contact>> = flow {
        val trackEntities = contactDao.getContacts(ids)
        val tracks = contactDbConvertor.mapToContactList(trackEntities)
        emit(tracks)
    }

    override fun getIdsForPhoneAndAddress(phone: Int,address: Int): Flow<List<Int>> = flow {
        val contactIds = contactDao.getIdsForPhoneAndAddress(phone,address)
        emit(contactIds)
    }

    override suspend fun updateContactFavoriteStatus(contactId: Long, isFavorite: Boolean) {
        contactDao.updateContactFavoriteStatus(contactId, isFavorite)
    }

}