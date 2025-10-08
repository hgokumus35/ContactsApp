package com.hgokumus.contactsapp.domain.usecase.contacts

import com.hgokumus.contactsapp.data.local.entity.SearchUserEntity
import com.hgokumus.contactsapp.domain.repository.contacts.SearchRepository
import javax.inject.Inject

class GetSearchHistoryUseCase @Inject constructor(
    private val repository: SearchRepository
) {

    suspend fun getSearchHistory() : List<SearchUserEntity> {
        return repository.getSearchHistory()
    }
}