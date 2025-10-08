package com.hgokumus.contactsapp.data.remote.dto.contacts

data class GetAllUsersDTO(
    val data: AllUsersDTO
)

data class AllUsersDTO(
    val users: List<UserDTO>
)

data class UserDTO(
    val id: String,
    val createdAt: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profileImageUrl: String
)