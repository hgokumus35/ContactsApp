package com.hgokumus.contactsapp.domain.usecase.contacts

import com.hgokumus.contactsapp.presentation.common.BaseApiUseCase
import com.hgokumus.contactsapp.domain.repository.contacts.ContactsRepository
import com.hgokumus.contactsapp.utils.NetworkError
import com.hgokumus.contactsapp.utils.Result
import javax.inject.Inject

class DeleteUserUseCase @Inject constructor(
    private val repository: ContactsRepository
) : BaseApiUseCase<Unit, String>() {

    override suspend fun execute(param: String): Result<Unit, NetworkError> {
        return repository.deleteUser(param)
    }

    suspend fun delete(param: String) = execute(param)
}