package com.hgokumus.contactsapp.di

import com.hgokumus.contactsapp.domain.repository.contacts.ContactsRepository
import com.hgokumus.contactsapp.domain.repository.contacts.ContactsRepositoryImpl
import com.hgokumus.contactsapp.domain.repository.contacts.SearchRepository
import com.hgokumus.contactsapp.domain.repository.contacts.SearchRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindContactsRepository(
        impl: ContactsRepositoryImpl
    ) : ContactsRepository

    @Binds
    abstract fun bindSearchRepository(
        impl: SearchRepositoryImpl
    ) : SearchRepository
}