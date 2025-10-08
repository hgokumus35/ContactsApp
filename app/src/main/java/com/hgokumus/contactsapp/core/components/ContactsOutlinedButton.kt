package com.hgokumus.contactsapp.core.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hgokumus.contactsapp.ui.theme.contactsBlack950Color
import kotlinx.coroutines.launch

@Composable
fun ContactsOutlinedButton(
    modifier: Modifier = Modifier,
    text: String,
    textColor: Color? = null,
    textFontSize: TextUnit = 14.sp,
    maxLines: Int = Int.MAX_VALUE,
    shape: Shape = RoundedCornerShape(50),
    style: TextStyle = MaterialTheme.typography.headlineSmall,
    enabled: Boolean = true,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    containerColor: Color,
    disabledContainerColor: Color? = null,
    disabledColor: Color? = null,
    borderStroke: BorderStroke? = BorderStroke(1.dp, contactsBlack950Color()),
    prefix: @Composable () -> Unit? = {},
    onClick: () -> Unit
) {

    val coroutineScope = rememberCoroutineScope()
    var lastClickTime = remember { 0L }

    OutlinedButton(
        modifier = modifier,
        onClick = {
            val currentTime = System.currentTimeMillis()
            if (currentTime - lastClickTime > 500L) {
                lastClickTime = currentTime
                coroutineScope.launch {
                    onClick()
                }
            }
        },
        enabled = enabled,
        contentPadding = contentPadding,
        shape = shape,
        border = borderStroke,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = disabledColor ?: Color.Unspecified,
            disabledContainerColor = disabledContainerColor ?: Color.Unspecified,
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            prefix.let {
                prefix()

                Spacer(modifier = Modifier.width(8.dp))
            }

            ContactsText(
                text = text,
                color = textColor,
                fontSize = textFontSize,
                style = style,
                maxLines = maxLines
            )
        }
    }
}