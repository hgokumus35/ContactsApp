package com.hgokumus.contactsapp.domain.model.contacts

data class GetAllUsersUIModel(
    val users: Map<Char, List<UserUIModel>> = emptyMap()
)

data class UserUIModel(
    val id: String,
    val createdAt: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profileImageUrl: String,
    val isInEditMode: Boolean = false,
    val isAddedInContacts: Boolean = false
)

data class UserIdModel(
    val id: String
)