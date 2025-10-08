package com.hgokumus.contactsapp.domain.usecase.contacts

import com.hgokumus.contactsapp.presentation.common.BaseApiUseCase
import com.hgokumus.contactsapp.domain.model.contacts.UploadImageUIModel
import com.hgokumus.contactsapp.domain.repository.contacts.ContactsRepository
import com.hgokumus.contactsapp.utils.NetworkError
import com.hgokumus.contactsapp.utils.Result
import com.hgokumus.contactsapp.utils.map
import com.hgokumus.contactsapp.utils.onSuccess
import okhttp3.MultipartBody
import javax.inject.Inject

class PostUploadImageUseCase @Inject constructor(
    private val repository: ContactsRepository
) : BaseApiUseCase<UploadImageUIModel, MultipartBody.Part>() {

    override suspend fun execute(param: MultipartBody.Part): Result<UploadImageUIModel, NetworkError> {
        return repository.postUploadImage(param).map {
            UploadImageUIModel(
                imageUrl = it.data.imageUrl
            )
        }.onSuccess {
            it
        }
    }

    suspend fun post(param: MultipartBody.Part) = execute(param)
}