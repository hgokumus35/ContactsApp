package com.hgokumus.contactsapp.domain.repository.contacts

import com.hgokumus.contactsapp.data.local.dao.SearchDao
import com.hgokumus.contactsapp.data.local.entity.SearchUserEntity
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SearchRepositoryImpl @Inject constructor(
    private val searchDao: SearchDao
) : SearchRepository {

    override suspend fun getSearchHistory(): List<SearchUserEntity> {
        return searchDao.getSearchHistory()
            .sortedByDescending { it.searchCount }
    }

    override suspend fun insertOrUpdateSearchItem(searchItem: SearchUserEntity) {
        val existing = searchDao.getSearchItemsByText(searchItem.searchText)
        if (existing.isEmpty()) {
            searchDao.insertSearchItem(searchItem.copy(searchCount = 1))
        } else {
            val updatedSearchItem = existing.first().copy(searchCount = existing.first().searchCount + 1)
            searchDao.updateSearchItem(updatedSearchItem)
        }
    }

    override suspend fun deleteSearchItemById(id: Int) {
        return searchDao.deleteSearchItemById(id)
    }

    override suspend fun deleteAllSearchItems() {
        searchDao.deleteAllSearchItems()
    }
}