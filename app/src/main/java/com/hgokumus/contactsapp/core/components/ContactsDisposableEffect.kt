package com.hgokumus.contactsapp.core.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner

@Composable
fun ContactsDisposableEffect(
    lifecycleOwner: LifecycleOwner,
    onCreate: () -> Unit = {},
    onStart: () -> Unit = {},
    onResume: () -> Unit = {},
    onPause: () -> Unit = {},
    onStop: () -> Unit = {},
    onDestroy: () -> Unit = {}
) {
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_CREATE -> {
                    onCreate.invoke()
                }
                Lifecycle.Event.ON_START -> {
                    onStart.invoke()
                }
                Lifecycle.Event.ON_RESUME -> {
                    onResume.invoke()
                }
                Lifecycle.Event.ON_PAUSE -> {
                    onPause.invoke()
                }
                Lifecycle.Event.ON_STOP -> {
                    onStop.invoke()
                }
                Lifecycle.Event.ON_DESTROY -> {
                    onDestroy.invoke()
                }
                else -> Unit
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }
}