package com.hgokumus.contactsapp.presentation.contacts.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hgokumus.contactsapp.R
import com.hgokumus.contactsapp.core.components.ContactsModalBottomSheet
import com.hgokumus.contactsapp.core.components.ContactsOutlinedButton
import com.hgokumus.contactsapp.core.components.ContactsText
import com.hgokumus.contactsapp.presentation.contacts.viewmodel.DeleteContactBottomSheetViewModel
import com.hgokumus.contactsapp.ui.theme.contactsBlack100Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack900Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack950Color
import com.hgokumus.contactsapp.ui.theme.contactsWhiteColor
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeleteContactBottomSheet(
    id: String,
    onDismissRequest: () -> Unit,
    onDeleteUserSuccess: () -> Unit
) {

    val viewModel = hiltViewModel<DeleteContactBottomSheetViewModel>()

    val deleteUserSuccess: Boolean by viewModel.deleteUserSuccess.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    LaunchedEffect(deleteUserSuccess) {
        if (deleteUserSuccess) {
            delay(500L)
            viewModel.clearDeleteUserSuccess()
            onDismissRequest.invoke()
            onDeleteUserSuccess.invoke()
        }
    }

    ContactsModalBottomSheet(
        onDismissRequest = onDismissRequest
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(0.1f),
                color = contactsBlack100Color(),
                thickness = 4.dp
            )

            Spacer(modifier = Modifier.height(16.dp))

            ContactsText(
                text = stringResource(R.string.contacts_delete_contact_text),
                style = MaterialTheme.typography.headlineSmall,
                color = contactsBlack900Color()
            )

            Spacer(modifier = Modifier.height(8.dp))

            ContactsText(
                text = stringResource(R.string.contacts_sure_to_delete_text),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium,
                color = contactsBlack900Color()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                ContactsOutlinedButton(
                    modifier = Modifier.weight(1f),
                    text = stringResource(R.string.contacts_no_text),
                    textColor = contactsBlack950Color(),
                    style = MaterialTheme.typography.titleLarge,
                    contentPadding = PaddingValues(16.dp),
                    containerColor = contactsWhiteColor(),
                    onClick = onDismissRequest
                )

                Spacer(modifier = Modifier.width(16.dp))

                ContactsOutlinedButton(
                    modifier = Modifier.weight(1f),
                    text = stringResource(R.string.contacts_yes_text),
                    textColor = contactsWhiteColor(),
                    style = MaterialTheme.typography.titleLarge,
                    contentPadding = PaddingValues(16.dp),
                    containerColor = contactsBlack950Color(),
                    onClick = {
                        viewModel.deleteUser(id)
                    }
                )
            }
        }
    }
}