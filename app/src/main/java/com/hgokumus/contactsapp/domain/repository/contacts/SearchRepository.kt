package com.hgokumus.contactsapp.domain.repository.contacts

import com.hgokumus.contactsapp.data.local.entity.SearchUserEntity

interface SearchRepository {

    suspend fun getSearchHistory(): List<SearchUserEntity>
    suspend fun insertOrUpdateSearchItem(searchItem: SearchUserEntity)
    suspend fun deleteSearchItemById(id: Int)
    suspend fun deleteAllSearchItems()
}