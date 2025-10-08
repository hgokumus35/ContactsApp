package com.hgokumus.contactsapp.domain.repository.contacts

import com.hgokumus.contactsapp.utils.NetworkError
import com.hgokumus.contactsapp.utils.Result
import com.hgokumus.contactsapp.data.remote.api.ContactsService
import com.hgokumus.contactsapp.data.remote.dto.contacts.GetAllUsersDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.GetUserDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.PostUserDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.PostUserRequestDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.PutUserDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.PutUserRequestDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.UploadImageDTO
import com.hgokumus.contactsapp.utils.handleApi
import okhttp3.MultipartBody
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ContactsRepositoryImpl @Inject constructor(
    private val contactsService: ContactsService
) : ContactsRepository {
    override suspend fun getUser(id: String): Result<GetUserDTO, NetworkError> {
        return handleApi {
            contactsService.getUser(id)
        }
    }

    override suspend fun getAllUsers(): Result<GetAllUsersDTO, NetworkError> {
        return handleApi {
            contactsService.getAllUsers()
        }
    }

    override suspend fun postUser(request: PostUserRequestDTO): Result<PostUserDTO, NetworkError> {
        return handleApi {
            contactsService.postUser(request)
        }
    }

    override suspend fun putUser(id: String, request: PutUserRequestDTO): Result<PutUserDTO, NetworkError> {
        return handleApi {
            contactsService.putUser(id, request)
        }
    }

    override suspend fun deleteUser(id: String): Result<Unit, NetworkError> {
        return handleApi {
            contactsService.deleteUser(id)
        }
    }

    override suspend fun postUploadImage(image: MultipartBody.Part): Result<UploadImageDTO, NetworkError> {
        return handleApi {
            contactsService.postUploadImage(image)
        }
    }
}