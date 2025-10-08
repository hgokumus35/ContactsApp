package com.hgokumus.contactsapp.domain.model.contacts

data class PostUserUIModel(
    val id: String,
    val createdAt: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profileImageUrl: String
)