package com.hgokumus.contactsapp.presentation.contacts.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hgokumus.contactsapp.R
import com.hgokumus.contactsapp.core.components.ContactsDisposableEffect
import com.hgokumus.contactsapp.core.components.ContactsIcon
import com.hgokumus.contactsapp.core.components.ContactsModalBottomSheet
import com.hgokumus.contactsapp.core.components.ContactsOutlinedTextFieldValue
import com.hgokumus.contactsapp.core.components.ContactsShadowImage
import com.hgokumus.contactsapp.core.components.ContactsText
import com.hgokumus.contactsapp.core.extensions.safeGet
import com.hgokumus.contactsapp.data.remote.dto.BottomSheetDTO
import com.hgokumus.contactsapp.ui.getContactIcon
import com.hgokumus.contactsapp.presentation.contacts.ContactsBottomSheetType
import com.hgokumus.contactsapp.presentation.contacts.viewmodel.AddContactBottomSheetViewModel
import com.hgokumus.contactsapp.ui.theme.contactsBlack200Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack400Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack950Color
import com.hgokumus.contactsapp.ui.theme.contactsPrimaryBlueColor
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddContactBottomSheet(
    onDismissRequest: () -> Unit,
    onPostUserSuccess: () -> Unit
) {
    val viewModel = hiltViewModel<AddContactBottomSheetViewModel>()

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true,
        confirmValueChange = {
            it == SheetValue.Expanded
        }
    )

    val firstNameInput: TextFieldValue by viewModel.firstNameTextFieldValue.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val lastNameInput: TextFieldValue by viewModel.lastNameTextFieldValue.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val phoneNumberInput: TextFieldValue by viewModel.phoneNumberTextFieldValue.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val profileImageUrl: String by viewModel.profileImageUrl.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val isDoneButtonEnabled: Boolean by viewModel.isDoneButtonEnabled.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val postUserSuccess: Boolean by viewModel.postUserSuccess.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val showBottomSheet: BottomSheetDTO? by viewModel.showBottomSheet.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    LaunchedEffect(postUserSuccess) {
        if (postUserSuccess) {
            delay(500L)
            viewModel.clearAllFields()
            onDismissRequest.invoke()
            onPostUserSuccess.invoke()
        }
    }

    ContactsDisposableEffect(
        lifecycleOwner = LocalLifecycleOwner.current,
        onDestroy = {
            viewModel.clearAllFields()
        }
    )

    showBottomSheet?.let { bottomSheet ->
        if (bottomSheet.show.safeGet()) {
            when (bottomSheet.type) {
                ContactsBottomSheetType.ADD_PHOTO -> {
                    AddPhotoBottomSheet(
                        onDismissRequest = {
                            viewModel.dismissBottomSheet()
                        },
                        onPostUploadImageSuccess = { imageUrl ->
                            viewModel.updateProfileImageUrl(imageUrl)
                        }
                    )
                }
            }
        }
    }

    ContactsModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = onDismissRequest
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.95f)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ContactsText(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = {
                                viewModel.clearAllFields()
                                onDismissRequest.invoke()
                            }
                        ),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Medium,
                    text = stringResource(R.string.contacts_cancel_text),
                    color = contactsPrimaryBlueColor(),
                    align = TextAlign.Start
                )

                ContactsText(
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    text = stringResource(R.string.contacts_new_contact_text),
                    color = contactsBlack950Color()
                )

                ContactsText(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = {
                                if (isDoneButtonEnabled) {
                                    viewModel.postUser()
                                }
                            }
                        ),
                    style = MaterialTheme.typography.titleLarge,
                    text = stringResource(R.string.contacts_done_text),
                    color = if (isDoneButtonEnabled) contactsPrimaryBlueColor() else contactsBlack200Color(),
                    align = TextAlign.End
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AnimatedVisibility(profileImageUrl.isEmpty()) {
                    ContactsIcon(
                        modifier = Modifier.size(96.dp),
                        painter = painterResource(getContactIcon())
                    )
                }

                AnimatedVisibility(profileImageUrl.isNotEmpty()) {
                    ContactsShadowImage(
                        imageUrl = profileImageUrl
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                ContactsText(
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {
                            viewModel.openAddPhotoBottomSheet()
                        }
                    ),
                    style = MaterialTheme.typography.titleLarge,
                    text = if (profileImageUrl.isEmpty()) {
                        stringResource(R.string.contacts_add_photo_text)
                    } else {
                        stringResource(R.string.contacts_change_photo_text)
                    },
                    color = contactsPrimaryBlueColor()
                )

                Spacer(modifier = Modifier.height(32.dp))

                ContactsOutlinedTextFieldValue(
                    modifier = Modifier.fillMaxWidth(),
                    value = firstNameInput,
                    onValueChange = {
                        viewModel.updateFirstNameTextFieldValue(it)
                    },
                    textStyle = MaterialTheme.typography.titleMedium,
                    placeholder = {
                        ContactsText(
                            modifier = Modifier.fillMaxWidth(),
                            style = MaterialTheme.typography.titleMedium,
                            text = stringResource(R.string.contacts_first_name_text),
                            color = contactsBlack400Color()
                        )
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Default
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                ContactsOutlinedTextFieldValue(
                    modifier = Modifier.fillMaxWidth(),
                    value = lastNameInput,
                    onValueChange = {
                        viewModel.updateLastNameTextFieldValue(it)
                    },
                    textStyle = MaterialTheme.typography.titleMedium,
                    placeholder = {
                        ContactsText(
                            modifier = Modifier.fillMaxWidth(),
                            style = MaterialTheme.typography.titleMedium,
                            text = stringResource(R.string.contacts_last_name_text),
                            color = contactsBlack400Color()
                        )
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Default
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                ContactsOutlinedTextFieldValue(
                    modifier = Modifier.fillMaxWidth(),
                    value = phoneNumberInput,
                    onValueChange = {
                        viewModel.updatePhoneNumberTextFieldValue(it)
                    },
                    textStyle = MaterialTheme.typography.titleMedium,
                    placeholder = {
                        ContactsText(
                            modifier = Modifier.fillMaxWidth(),
                            style = MaterialTheme.typography.titleMedium,
                            text = stringResource(R.string.contacts_phone_number_text),
                            color = contactsBlack400Color()
                        )
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone,
                        imeAction = ImeAction.Default
                    )
                )
            }
        }
    }
}