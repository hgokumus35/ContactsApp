package com.hgokumus.contactsapp.core.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import com.hgokumus.contactsapp.ui.theme.contactsBlack400Color

@Composable
fun ContactsText(
    modifier: Modifier = Modifier,
    text: String,
    color: Color? = contactsBlack400Color(),
    fontStyle: FontStyle = FontStyle.Normal,
    fontWeight: FontWeight? = null,
    style: TextStyle = MaterialTheme.typography.headlineSmall,
    fontSize: TextUnit = TextUnit.Unspecified,
    align: TextAlign = TextAlign.Start,
    overFlow: TextOverflow = TextOverflow.Ellipsis,
    maxLines: Int = Int.MAX_VALUE
) {
    Text(
        modifier = modifier,
        text = text,
        color = color ?: Color.White,
        fontStyle = fontStyle,
        fontWeight = fontWeight,
        style = style,
        fontSize = fontSize,
        textAlign = align,
        overflow = overFlow,
        maxLines = maxLines
    )
}