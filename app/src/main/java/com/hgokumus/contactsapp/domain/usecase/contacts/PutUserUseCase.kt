package com.hgokumus.contactsapp.domain.usecase.contacts

import com.hgokumus.contactsapp.presentation.common.BaseApiUseCase
import com.hgokumus.contactsapp.data.remote.dto.contacts.PutUserRequestDTO
import com.hgokumus.contactsapp.domain.model.contacts.PutUserRequest
import com.hgokumus.contactsapp.domain.model.contacts.PutUserUIModel
import com.hgokumus.contactsapp.domain.repository.contacts.ContactsRepository
import com.hgokumus.contactsapp.utils.NetworkError
import com.hgokumus.contactsapp.utils.Result
import com.hgokumus.contactsapp.utils.map
import com.hgokumus.contactsapp.utils.onSuccess
import javax.inject.Inject

class PutUserUseCase @Inject constructor(
    private val repository: ContactsRepository
) : BaseApiUseCase<PutUserUIModel, PutUserRequest>() {

    override suspend fun execute(param: PutUserRequest): Result<PutUserUIModel, NetworkError> {
        val request = PutUserRequestDTO(
            firstName = param.firstName,
            lastName = param.lastName,
            phoneNumber = param.phoneNumber,
            profileImageUrl = param.profileImageUrl
        )
        return repository.putUser(
            id = param.id,
            request = request
        ).map {
            PutUserUIModel(
                id = it.data.id,
                createdAt = it.data.createdAt,
                firstName = it.data.firstName,
                lastName = it.data.lastName,
                phoneNumber = it.data.phoneNumber,
                profileImageUrl = it.data.profileImageUrl
            )
        }.onSuccess {
            it
        }
    }

    suspend fun put(param: PutUserRequest) = execute(param)
}