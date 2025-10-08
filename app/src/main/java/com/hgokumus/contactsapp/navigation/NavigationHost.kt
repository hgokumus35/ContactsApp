package com.hgokumus.contactsapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.hgokumus.contactsapp.presentation.contacts.ui.ContactsScreen

@Composable
fun NavigationHost(
    navController: NavHostController,
    startDestination: NavigationRoute
) {

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<NavigationRoute.ContactsScreen> {
            ContactsScreen()
        }
    }
}