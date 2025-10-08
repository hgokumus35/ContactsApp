package com.hgokumus.contactsapp.core.extensions

import android.content.Context
import android.net.Uri
import android.provider.ContactsContract

fun Context.isAddedInContacts(
    phoneNumber: String
) : Boolean {
    if (phoneNumber.isEmpty()) return false

    val uri = Uri.withAppendedPath(
        ContactsContract.PhoneLookup.CONTENT_FILTER_URI,
        Uri.encode(phoneNumber.safeGet())
    )

    this.contentResolver.query(
        uri,
        arrayOf(ContactsContract.PhoneLookup._ID),
        null,
        null,
        null
    ).use { cursor ->
        return cursor != null && cursor.moveToFirst()
    }
}