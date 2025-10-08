package com.hgokumus.contactsapp.core.components

import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter

@Composable
fun ContactsIcon(
    modifier: Modifier = Modifier,
    painter: Painter,
    tint: Color = Color.Unspecified,
    contentDescription: String? = ""
) {
    Icon(
        modifier = modifier,
        painter = painter,
        tint = tint,
        contentDescription = contentDescription
    )
}