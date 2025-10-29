package com.example.jc.data.convertor

import com.example.jc.data.Contact
import com.example.jc.data.ContactEntity

class ContactDbConvertor {
    fun mapToContact(contactEntity: ContactEntity): Contact {
        return Contact(
            id = contactEntity.id,
            name = contactEntity.name,
            surname = contactEntity.surname,
            familyName = contactEntity.familyName,
            imageRes = contactEntity.imageRes,
            isFavorite = contactEntity.isFavorite,
            phone = contactEntity.phone,
            address = contactEntity.address,
            email = contactEntity.email
        )
    }

    fun mapToContactEntity(contact: Contact): ContactEntity {
        return ContactEntity(
            id = contact.id,
            name = contact.name,
            surname = contact.surname,
            familyName = contact.familyName,
            imageRes = contact.imageRes,
            isFavorite = contact.isFavorite,
            phone = contact.phone,
            address = contact.address,
            email = contact.email
        )
    }

    fun mapToContactList(contactEntities: List<ContactEntity>): List<Contact> {
        return contactEntities.map { mapToContact(it) }
    }

    fun mapToContactEntityList(contacts: List<Contact>): List<ContactEntity> {
        return contacts.map { mapToContactEntity(it) }
    }
}