package com.hgokumus.contactsapp.data.remote.dto.contacts

data class GetUserDTO(
    val data: GetUserData
)

data class GetUserData(
    val id: String,
    val createdAt: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profileImageUrl: String
)