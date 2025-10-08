package com.hgokumus.contactsapp.data.remote.dto.contacts

data class PutUserRequestDTO(
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profileImageUrl: String
)