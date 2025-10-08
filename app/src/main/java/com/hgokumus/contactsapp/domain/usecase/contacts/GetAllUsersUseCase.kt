package com.hgokumus.contactsapp.domain.usecase.contacts

import com.hgokumus.contactsapp.presentation.common.BaseApiUseCase
import com.hgokumus.contactsapp.domain.repository.contacts.ContactsRepository
import com.hgokumus.contactsapp.domain.model.contacts.GetAllUsersUIModel
import com.hgokumus.contactsapp.domain.model.contacts.UserUIModel
import com.hgokumus.contactsapp.utils.NetworkError
import com.hgokumus.contactsapp.utils.Result
import com.hgokumus.contactsapp.utils.map
import com.hgokumus.contactsapp.utils.onSuccess
import javax.inject.Inject

class GetAllUsersUseCase @Inject constructor(
    private val repository: ContactsRepository
) : BaseApiUseCase<GetAllUsersUIModel, Unit>() {

    override suspend fun execute(param: Unit): Result<GetAllUsersUIModel, NetworkError> {
        return repository.getAllUsers().map { response ->
            val groupedUsers = response.data.users
                .filter { it.firstName.isNotEmpty() }
                .groupBy { it.firstName.first().uppercaseChar() }
                .toSortedMap()
                .mapValues { (_, users) ->
                    users
                        .sortedBy { it.firstName }
                        .map { user ->
                            UserUIModel(
                                id = user.id,
                                createdAt = user.createdAt,
                                firstName = user.firstName,
                                lastName = user.lastName,
                                phoneNumber = user.phoneNumber,
                                profileImageUrl = user.profileImageUrl,
                                isInEditMode = false
                            )
                        }
                }
            GetAllUsersUIModel(
                users = groupedUsers
            )
        }.onSuccess {
            it
        }
    }

    suspend fun get(param: Unit = Unit) = execute(param)
}