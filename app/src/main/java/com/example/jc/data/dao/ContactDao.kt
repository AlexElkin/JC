package com.example.jc.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.jc.data.ContactEntity

@Dao
interface ContactDao {
    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insertContact(contact: ContactEntity): Long

    @Query("DELETE FROM contacts_table WHERE id IN (:ids)")
    suspend fun deleteContactEntity(ids: List<Int>)

    @Query("SELECT * FROM contacts_table")
    suspend fun getContacts(): List<ContactEntity>

    @Query("SELECT * FROM contacts_table WHERE id IN (:ids)")
    suspend fun getContacts(ids: List<Long>): List<ContactEntity>

    @Query("SELECT id FROM contacts_table WHERE contact_phone = :phone AND  contact_address = :address")
    suspend fun getIdsForPhoneAndAddress(phone: Int,address: Int) : List<Int>
    @Query("UPDATE contacts_table SET contact_isFavorite = :isFavorite WHERE id = :contactId")
    suspend fun updateContactFavoriteStatus(contactId: Long, isFavorite: Boolean)
}