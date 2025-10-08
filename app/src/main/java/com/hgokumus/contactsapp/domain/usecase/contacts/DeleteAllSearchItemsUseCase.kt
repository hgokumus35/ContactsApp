package com.hgokumus.contactsapp.domain.usecase.contacts

import com.hgokumus.contactsapp.domain.repository.contacts.SearchRepository
import javax.inject.Inject

class DeleteAllSearchItemsUseCase @Inject constructor(
    private val repository: SearchRepository
) {

    suspend fun deleteAllSearchItems() {
        repository.deleteAllSearchItems()
    }
}