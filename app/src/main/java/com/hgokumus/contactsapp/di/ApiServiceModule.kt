package com.hgokumus.contactsapp.di

import com.hgokumus.contactsapp.data.remote.api.ContactsService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiServiceModule {

    @Provides
    @Singleton
    fun provideContactsService(
        retrofit: Retrofit
    ) : ContactsService {
        return retrofit.create(ContactsService::class.java)
    }
}