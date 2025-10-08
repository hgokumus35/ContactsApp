package com.hgokumus.contactsapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.hgokumus.contactsapp.data.local.dao.SearchDao
import com.hgokumus.contactsapp.data.local.entity.SearchUserEntity

@Database(
    entities = [SearchUserEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun searchDao() : SearchDao
}