package com.hgokumus.contactsapp.domain.usecase.contacts

import com.hgokumus.contactsapp.data.local.entity.SearchUserEntity
import com.hgokumus.contactsapp.domain.repository.contacts.SearchRepository
import javax.inject.Inject

class InsertOrUpdateSearchItemUseCase @Inject constructor(
    private val repository: SearchRepository
) {

    suspend fun insertOrUpdateSearchItem(item: SearchUserEntity) {
        repository.insertOrUpdateSearchItem(item)
    }
}