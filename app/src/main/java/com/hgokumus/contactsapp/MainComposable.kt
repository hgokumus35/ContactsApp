package com.hgokumus.contactsapp

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.navigation.compose.rememberNavController
import com.hgokumus.contactsapp.navigation.NavigationHost
import com.hgokumus.contactsapp.navigation.NavigationRoute

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainComposable() {

    val rootNavController = rememberNavController()
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    Scaffold(
        modifier = Modifier
            .imePadding()
            .nestedScroll(scrollBehavior.nestedScrollConnection)
    ) {
        val localFocusManager = LocalFocusManager.current

        Box(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = {
                            localFocusManager.clearFocus()
                        }
                    )
                }
        ) {
            Surface {
                NavigationHost(
                    navController = rootNavController,
                    startDestination = NavigationRoute.ContactsScreen
                )
            }
        }
    }
}