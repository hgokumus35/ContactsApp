package com.hgokumus.contactsapp.domain.usecase.contacts

import com.hgokumus.contactsapp.presentation.common.BaseApiUseCase
import com.hgokumus.contactsapp.data.remote.dto.contacts.PostUserRequestDTO
import com.hgokumus.contactsapp.domain.model.contacts.PostUserRequest
import com.hgokumus.contactsapp.domain.model.contacts.PostUserUIModel
import com.hgokumus.contactsapp.domain.repository.contacts.ContactsRepository
import com.hgokumus.contactsapp.utils.NetworkError
import com.hgokumus.contactsapp.utils.Result
import com.hgokumus.contactsapp.utils.map
import com.hgokumus.contactsapp.utils.onSuccess
import javax.inject.Inject

class PostUserUseCase @Inject constructor(
    private val repository: ContactsRepository
) : BaseApiUseCase<PostUserUIModel, PostUserRequest>() {

    override suspend fun execute(param: PostUserRequest): Result<PostUserUIModel, NetworkError> {
        val request = PostUserRequestDTO(
            firstName = param.firstName,
            lastName = param.lastName,
            phoneNumber = param.phoneNumber,
            profileImageUrl = param.profileImageUrl
        )
        return repository.postUser(request).map {
            PostUserUIModel(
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

    suspend fun post(param: PostUserRequest) = execute(param)
}