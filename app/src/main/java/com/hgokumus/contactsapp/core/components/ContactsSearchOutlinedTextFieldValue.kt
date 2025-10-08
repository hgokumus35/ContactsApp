package com.hgokumus.contactsapp.core.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hgokumus.contactsapp.ui.getSearchIcon
import com.hgokumus.contactsapp.ui.theme.contactsBlack300Color
import com.hgokumus.contactsapp.ui.theme.contactsWhiteColor

@Composable
fun ContactsSearchOutlinedTextFieldValue(
    modifier: Modifier = Modifier,
    searchValue: TextFieldValue,
    placeHolderText: String? = "",
    placeHolderColor: Color? = null,
    leadingIconTintColor: Color = contactsBlack300Color(),
    keyboardOptions: KeyboardOptions = KeyboardOptions(
        keyboardType = KeyboardType.Unspecified,
        imeAction = ImeAction.Search
    ),
    onSearchClick: () -> Unit,
    updateSearchValue: (TextFieldValue) -> Unit
) {
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    ContactsOutlinedTextFieldValue(
        modifier = modifier.fillMaxWidth(),
        value = searchValue,
        onValueChange = updateSearchValue,
        singleLine = true,
        leadingIcon = {
            ContactsIcon(
                modifier = Modifier
                    .size(24.dp)
                    .padding(start = 4.dp),
                painter = painterResource(getSearchIcon()),
                tint = leadingIconTintColor
            )
        },
        keyboardOptions = keyboardOptions,
        keyboardActions = KeyboardActions(
            onSearch = {
                onSearchClick.invoke()
                keyboardController?.hide()
                focusManager.clearFocus(true)
            }
        ),
        colors = TextFieldDefaults.colors().copy(
            focusedContainerColor = contactsWhiteColor(),
            unfocusedContainerColor = contactsWhiteColor(),
            disabledContainerColor = contactsWhiteColor(),
            unfocusedIndicatorColor = contactsWhiteColor(),
            disabledIndicatorColor = contactsWhiteColor()
        ),
        shape = RoundedCornerShape(8.dp),
        placeholder = placeHolderText?.let {
            {
                ContactsText(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 2.dp),
                    style = MaterialTheme.typography.titleMedium,
                    text = it,
                    color = placeHolderColor ?: contactsBlack300Color(),
                    fontSize = 14.sp
                )
            }
        }
    )
}