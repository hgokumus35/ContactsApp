package com.hgokumus.contactsapp.domain.model.contacts

data class PutUserRequest(
    val id: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profileImageUrl: String
)