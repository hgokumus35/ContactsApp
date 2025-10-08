package com.hgokumus.contactsapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "search_history_user")
data class SearchUserEntity(
    @PrimaryKey(autoGenerate = true) val searchHistoryId: Int = 0,
    val searchText: String,
    val searchCount: Int = 0
)