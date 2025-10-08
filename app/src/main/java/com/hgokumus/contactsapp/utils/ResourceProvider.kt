package com.hgokumus.contactsapp.utils

import android.content.Context
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ResourceProvider @Inject constructor(
    private val context: Context
) {
    fun getContext(): Context {
        return context
    }
}