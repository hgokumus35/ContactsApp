package com.hgokumus.contactsapp.domain.usecase.contacts

import com.hgokumus.contactsapp.presentation.common.BaseApiUseCase
import com.hgokumus.contactsapp.domain.model.contacts.UserUIModel
import com.hgokumus.contactsapp.domain.repository.contacts.ContactsRepository
import com.hgokumus.contactsapp.utils.NetworkError
import com.hgokumus.contactsapp.utils.Result
import com.hgokumus.contactsapp.utils.map
import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val repository: ContactsRepository
) : BaseApiUseCase<UserUIModel, String>() {

    override suspend fun execute(param: String): Result<UserUIModel, NetworkError> {
        return repository.getUser(param).map {
            UserUIModel(
                id = it.data.id,
                createdAt = it.data.createdAt,
                firstName = it.data.firstName,
                lastName = it.data.lastName,
                phoneNumber = it.data.phoneNumber,
                profileImageUrl = it.data.profileImageUrl
            )
        }
    }

    suspend fun get(param: String) = execute(param)
}