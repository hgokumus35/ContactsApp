package com.hgokumus.contactsapp.domain.repository.contacts

import com.hgokumus.contactsapp.data.remote.dto.contacts.GetAllUsersDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.GetUserDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.PostUserDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.PostUserRequestDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.PutUserDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.PutUserRequestDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.UploadImageDTO
import com.hgokumus.contactsapp.utils.NetworkError
import com.hgokumus.contactsapp.utils.Result
import okhttp3.MultipartBody

interface ContactsRepository {

    suspend fun getUser(id: String) : Result<GetUserDTO, NetworkError>

    suspend fun getAllUsers() : Result<GetAllUsersDTO, NetworkError>

    suspend fun postUser(request: PostUserRequestDTO) : Result<PostUserDTO, NetworkError>

    suspend fun putUser(id: String, request: PutUserRequestDTO) : Result<PutUserDTO, NetworkError>

    suspend fun deleteUser(id: String) : Result<Unit, NetworkError>

    suspend fun postUploadImage(image: MultipartBody.Part) : Result<UploadImageDTO, NetworkError>
}