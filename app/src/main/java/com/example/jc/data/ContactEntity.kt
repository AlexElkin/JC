package com.example.jc.data

import android.os.Parcelable
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize
@Entity(tableName = "contacts_table")
@Parcelize
data class ContactEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "contact_name")
    val name: String, //Имя
    @ColumnInfo(name = "contact_surname")
    val surname: String? = null, //Отчество
    @ColumnInfo(name = "contact_familyName")
    val familyName: String, //Фамилия
    @ColumnInfo(name = "contact_imageRes")
    val imageRes: Int? = null,//Ресурс фотографии
    @ColumnInfo(name = "contact_isFavorite")
    val isFavorite: Boolean = false,//Признак избранного контакта
    @ColumnInfo(name = "contact_phone")
    val phone: String, //Телефон
    @ColumnInfo(name = "contact_address")
    val address: String, //Адрес
    @ColumnInfo(name = "contact_email")
    val email: String? = null, //E-mail
) : Parcelable
