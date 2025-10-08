package com.hgokumus.contactsapp.presentation.contacts.ui

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hgokumus.contactsapp.R
import com.hgokumus.contactsapp.core.components.ContactsIcon
import com.hgokumus.contactsapp.core.components.ContactsModalBottomSheet
import com.hgokumus.contactsapp.core.components.ContactsOutlinedButton
import com.hgokumus.contactsapp.core.components.ContactsOutlinedTextFieldValue
import com.hgokumus.contactsapp.core.components.ContactsShadowImage
import com.hgokumus.contactsapp.core.components.ContactsText
import com.hgokumus.contactsapp.core.components.ContactsToastMessage
import com.hgokumus.contactsapp.core.components.ContactsToastType
import com.hgokumus.contactsapp.core.extensions.isAddedInContacts
import com.hgokumus.contactsapp.core.extensions.safeGet
import com.hgokumus.contactsapp.data.remote.dto.BottomSheetDTO
import com.hgokumus.contactsapp.domain.model.contacts.UserUIModel
import com.hgokumus.contactsapp.ui.getContactIcon
import com.hgokumus.contactsapp.ui.getDeleteIcon
import com.hgokumus.contactsapp.ui.getEditIcon
import com.hgokumus.contactsapp.ui.getInfoIcon
import com.hgokumus.contactsapp.ui.getSaveIcon
import com.hgokumus.contactsapp.ui.getThreeDotsIcon
import com.hgokumus.contactsapp.presentation.contacts.ContactsBottomSheetType
import com.hgokumus.contactsapp.presentation.contacts.viewmodel.ContactsDetailBottomSheetViewModel
import com.hgokumus.contactsapp.ui.theme.contactsBlack200Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack400Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack500Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack900Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack950Color
import com.hgokumus.contactsapp.ui.theme.contactsPrimaryBlueColor
import com.hgokumus.contactsapp.ui.theme.contactsRedColor
import com.hgokumus.contactsapp.ui.theme.contactsWhiteColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactsDetailBottomSheet(
    userUIModel: UserUIModel,
    onDismissRequest: () -> Unit,
    onPutUserSuccess: () -> Unit,
    onDeleteUserSuccess: () -> Unit,
    onContactAddSuccess: () -> Unit
) {

    val context = LocalContext.current

    val viewModel = hiltViewModel<ContactsDetailBottomSheetViewModel>()

    val userModel: UserUIModel? by viewModel.userUIModel.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val firstNameInput: TextFieldValue by viewModel.firstNameTextFieldValue.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val lastNameTextFieldValue: TextFieldValue by viewModel.lastNameTextFieldValue.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val phoneNumberTextFieldValue: TextFieldValue by viewModel.phoneNumberTextFieldValue.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val profileImageUrl: String by viewModel.profileImageUrl.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val isInEditMode: Boolean by viewModel.isInEditMode.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val isDoneButtonEnabled: Boolean by viewModel.isDoneButtonEnabled.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val putUserSuccess: Boolean by viewModel.putUserSuccess.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val permissionsGranted: Boolean by viewModel.permissionsGranted.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val showBottomSheet: BottomSheetDTO? by viewModel.showBottomSheet.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    var showToast by remember { mutableStateOf(false) }

    var toastMessage by remember { mutableStateOf("") }

    val permissionsLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        val isGranted = result.all { it.value }
        viewModel.updatePermissionsStatus(isGranted)
    }

    val addUserToTheContactsLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (context.isAddedInContacts(userModel?.phoneNumber.safeGet())) {
            onContactAddSuccess.invoke()
            onDismissRequest.invoke()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.getUser(
            id = userUIModel.id,
            isInEditMode = userUIModel.isInEditMode,
            isAddedInContacts = userUIModel.isAddedInContacts
        )
    }

    LaunchedEffect(putUserSuccess) {
        if (putUserSuccess) {
            viewModel.clearFields()
            onPutUserSuccess.invoke()
        }
    }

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
                is String -> {
                    DeleteContactBottomSheet(
                        id = bottomSheet.type,
                        onDismissRequest = {
                            viewModel.dismissBottomSheet()
                        },
                        onDeleteUserSuccess = {
                            onDeleteUserSuccess.invoke()
                            onDismissRequest.invoke()
                        }
                    )
                }
            }
        }
    }

    ContactsModalBottomSheet(
        onDismissRequest = onDismissRequest
    ) {
        if (showToast) {
            ContactsToastMessage(
                toastType = ContactsToastType.SUCCESS,
                message = toastMessage,
                onDismiss = {
                    showToast = false
                }
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.95f)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            AnimatedVisibility(isInEditMode) {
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
                                    viewModel.clearFields()
                                    viewModel.setIsInEditMode(false)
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
                        text = stringResource(R.string.contacts_edit_contact_text),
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
                                        viewModel.putUser()
                                    }
                                }
                            ),
                        style = MaterialTheme.typography.titleLarge,
                        text = stringResource(R.string.contacts_done_text),
                        color = if (isDoneButtonEnabled) contactsPrimaryBlueColor() else contactsBlack200Color(),
                        align = TextAlign.End
                    )
                }
            }

            AnimatedVisibility(!isInEditMode) {
                var expanded by remember { mutableStateOf(false) }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Box {
                        ContactsIcon(
                            modifier = Modifier.clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = { expanded = true }
                            ),
                            painter = painterResource(getThreeDotsIcon()),
                            tint = contactsBlack900Color()
                        )

                        DropdownMenu(
                            modifier = Modifier
                                .background(
                                    color = contactsWhiteColor(),
                                    shape = RoundedCornerShape(12.dp)
                                ),
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            DropdownMenuItem(
                                text = {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        ContactsText(
                                            text = stringResource(R.string.contacts_edit_contact_text),
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Medium,
                                            color = contactsBlack900Color()
                                        )

                                        Spacer(modifier = Modifier.width(16.dp))

                                        ContactsIcon(
                                            painter = painterResource(getEditIcon()),
                                            tint = contactsBlack400Color()
                                        )
                                    }
                                },
                                onClick = {
                                    expanded = false
                                    viewModel.setIsInEditMode(true)
                                }
                            )

                            HorizontalDivider(color = contactsBlack200Color())

                            DropdownMenuItem(
                                text = {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        ContactsText(
                                            text = stringResource(R.string.contacts_delete_text),
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Medium,
                                            color = contactsRedColor()
                                        )

                                        Spacer(modifier = Modifier.width(16.dp))

                                        ContactsIcon(
                                            painter = painterResource(getDeleteIcon()),
                                            tint = contactsRedColor()
                                        )
                                    }
                                },
                                onClick = {
                                    expanded = false
                                    viewModel.openDeleteContactBottomSheet(userModel?.id.safeGet())
                                }
                            )
                        }
                    }
                }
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
                            if (isInEditMode) viewModel.openAddPhotoBottomSheet()
                        }
                    ),
                    style = MaterialTheme.typography.titleLarge,
                    text = stringResource(R.string.contacts_change_photo_text),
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
                    enabled = isInEditMode,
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
                    value = lastNameTextFieldValue,
                    onValueChange = {
                        viewModel.updateLastNameTextFieldValue(it)
                    },
                    textStyle = MaterialTheme.typography.titleMedium,
                    enabled = isInEditMode,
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
                    value = phoneNumberTextFieldValue,
                    onValueChange = {
                        viewModel.updatePhoneNumberTextFieldValue(it)
                    },
                    textStyle = MaterialTheme.typography.titleMedium,
                    enabled = isInEditMode,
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

                Spacer(modifier = Modifier.height(48.dp))

                ContactsOutlinedButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(R.string.contacts_save_to_my_phone_contact_text),
                    textColor = if (userModel?.isAddedInContacts.safeGet()) contactsBlack200Color() else contactsBlack950Color(),
                    style = MaterialTheme.typography.titleLarge,
                    enabled = !userModel?.isAddedInContacts.safeGet(),
                    contentPadding = PaddingValues(16.dp),
                    containerColor = contactsWhiteColor(),
                    disabledContainerColor = contactsWhiteColor(),
                    borderStroke = BorderStroke(1.dp, if (userModel?.isAddedInContacts.safeGet()) contactsBlack200Color() else contactsBlack950Color()),
                    prefix = {
                        ContactsIcon(
                            painter = painterResource(getSaveIcon()),
                            tint = if (userModel?.isAddedInContacts.safeGet()) contactsBlack200Color() else contactsBlack950Color()
                        )
                    },
                    onClick = {
                        if (permissionsGranted) {
                            addUserToTheContactsLauncher.launch(viewModel.addUserToTheContacts())
                        } else {
                            permissionsLauncher.launch(viewModel.permissions)
                        }
                    }
                )

                AnimatedVisibility(userModel?.isAddedInContacts.safeGet()) {
                    Row(
                        modifier = Modifier.padding(top = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ContactsIcon(
                            painter = painterResource(getInfoIcon()),
                            tint = contactsBlack500Color()
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        ContactsText(
                            text = stringResource(R.string.contacts_already_saved_text),
                            style = MaterialTheme.typography.bodyMedium,
                            color = contactsBlack500Color(),
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}