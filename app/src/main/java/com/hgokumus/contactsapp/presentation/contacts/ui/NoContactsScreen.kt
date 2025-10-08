package com.hgokumus.contactsapp.presentation.contacts.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.hgokumus.contactsapp.R
import com.hgokumus.contactsapp.core.components.ContactsIcon
import com.hgokumus.contactsapp.core.components.ContactsText
import com.hgokumus.contactsapp.ui.getContactIcon
import com.hgokumus.contactsapp.ui.theme.contactsBlack900Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack950Color
import com.hgokumus.contactsapp.ui.theme.contactsPrimaryBlueColor

@Composable
fun NoContactsScreen(
    onAddContactClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        ContactsIcon(
            modifier = Modifier.size(72.dp),
            painter = painterResource(getContactIcon())
        )

        Spacer(modifier = Modifier.height(8.dp))

        ContactsText(
            text = stringResource(R.string.contacts_no_contacts_title_text),
            style = MaterialTheme.typography.headlineMedium,
            color = contactsBlack950Color()
        )

        Spacer(modifier = Modifier.height(8.dp))

        ContactsText(
            text = stringResource(R.string.contacts_no_contacts_info_text),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Medium,
            color = contactsBlack900Color()
        )

        Spacer(modifier = Modifier.height(16.dp))

        ContactsText(
            modifier = Modifier.clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onAddContactClick
            ),
            style = MaterialTheme.typography.titleLarge,
            text = stringResource(R.string.contacts_no_contacts_create_new_contact_text),
            color = contactsPrimaryBlueColor()
        )
    }
}