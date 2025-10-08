package com.hgokumus.contactsapp.domain.model.contacts

data class PutUserUIModel(
    val id: String,
    val createdAt: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val profileImageUrl: String
)