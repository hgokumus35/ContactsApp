package com.hgokumus.contactsapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.hgokumus.contactsapp.data.local.entity.SearchUserEntity

@Dao
interface SearchDao {

    @Query("SELECT * FROM search_history_user")
    suspend fun getSearchHistory(): List<SearchUserEntity>

    @Query("SELECT * FROM search_history_user WHERE searchText = :text COLLATE NOCASE")
    suspend fun getSearchItemsByText(text: String): List<SearchUserEntity>

    @Insert(onConflict = OnConflictStrategy.Companion.IGNORE)
    suspend fun insertSearchItem(item: SearchUserEntity): Long

    @Update
    suspend fun updateSearchItem(item: SearchUserEntity)

    @Query("DELETE FROM search_history_user WHERE searchHistoryId = :id")
    suspend fun deleteSearchItemById(id: Int)

    @Query("DELETE FROM search_history_user")
    suspend fun deleteAllSearchItems()
}