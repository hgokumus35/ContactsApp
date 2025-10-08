package com.hgokumus.contactsapp.data.remote.dto.contacts

data class PostUserDTO(
    val data: PostUser
)

data class PostUser(
    val id: String,
    val createdAt: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profileImageUrl: String
)