package com.hgokumus.contactsapp.navigation

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Serializable
@Parcelize
sealed class NavigationRoute : Parcelable {

    @Serializable
    @Parcelize
    data object ContactsScreen : NavigationRoute()
}