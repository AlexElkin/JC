package com.example.jc.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.jc.data.dao.ContactDao

@Database(version = 1, entities = [ContactEntity::class])
abstract class AppDatabase : RoomDatabase(){

    abstract fun contactDao(): ContactDao

}