package com.hgokumus.contactsapp.data.remote.api

import com.hgokumus.contactsapp.data.remote.dto.contacts.GetAllUsersDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.GetUserDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.PostUserDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.PostUserRequestDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.PutUserDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.PutUserRequestDTO
import com.hgokumus.contactsapp.data.remote.dto.contacts.UploadImageDTO
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path

interface ContactsService {

    @GET("/api/User/{id}")
    suspend fun getUser(
        @Path("id") id: String
    ) : Response<GetUserDTO>

    @GET("/api/User/GetAll")
    suspend fun getAllUsers() : Response<GetAllUsersDTO>

    @POST("/api/User")
    suspend fun postUser(
        @Body request: PostUserRequestDTO
    ) : Response<PostUserDTO>

    @PUT("/api/User/{id}")
    suspend fun putUser(
        @Path("id") id: String,
        @Body request: PutUserRequestDTO
    ) : Response<PutUserDTO>

    @DELETE("/api/User/{id}")
    suspend fun deleteUser(
        @Path("id") id: String
    ) : Response<Unit>

    @Multipart
    @POST("/api/User/UploadImage")
    suspend fun postUploadImage(
        @Part image: MultipartBody.Part
    ) : Response<UploadImageDTO>
}