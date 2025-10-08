package com.hgokumus.contactsapp.data.remote.dto.contacts

data class PutUserDTO(
    val data: PutUser
)

data class PutUser(
    val id: String,
    val createdAt: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profileImageUrl: String
)