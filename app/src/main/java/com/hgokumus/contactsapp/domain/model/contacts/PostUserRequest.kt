package com.hgokumus.contactsapp.domain.model.contacts

data class PostUserRequest(
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profileImageUrl: String
)