package com.hgokumus.contactsapp.domain.usecase.contacts

import com.hgokumus.contactsapp.domain.repository.contacts.SearchRepository
import javax.inject.Inject

class DeleteSearchItemUseCase @Inject constructor(
    private val repository: SearchRepository
) {

    suspend fun deleteSearchItemById(id: Int) {
        repository.deleteSearchItemById(id)
    }
}