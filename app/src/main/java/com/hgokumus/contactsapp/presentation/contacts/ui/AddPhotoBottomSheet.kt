package com.hgokumus.contactsapp.presentation.contacts.ui

import android.app.Activity
import android.graphics.BitmapFactory
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hgokumus.contactsapp.R
import com.hgokumus.contactsapp.core.components.ContactsIcon
import com.hgokumus.contactsapp.core.components.ContactsModalBottomSheet
import com.hgokumus.contactsapp.core.components.ContactsOutlinedButton
import com.hgokumus.contactsapp.core.components.ContactsText
import com.hgokumus.contactsapp.domain.model.contacts.UploadImageUIModel
import com.hgokumus.contactsapp.ui.getCameraIcon
import com.hgokumus.contactsapp.ui.getGalleryIcon
import com.hgokumus.contactsapp.presentation.contacts.viewmodel.AddPhotoBottomSheetViewModel
import com.hgokumus.contactsapp.ui.theme.contactsBlack950Color
import com.hgokumus.contactsapp.ui.theme.contactsPrimaryBlueColor
import com.hgokumus.contactsapp.ui.theme.contactsWhiteColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPhotoBottomSheet(
    onDismissRequest: () -> Unit,
    onPostUploadImageSuccess: (String) -> Unit
) {

    val context = LocalContext.current

    val viewModel = hiltViewModel<AddPhotoBottomSheetViewModel>()

    val uploadImageUIModel: UploadImageUIModel? by viewModel.uploadImageUIModel.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val postUploadImageSuccess: Boolean by viewModel.postUploadImageSuccess.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val takePhotoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { result ->
        if (result) {
            viewModel.processTakePhotoResult()
        }
    }

    val pickImageFromGalleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult(),
        onResult = { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                result.data?.data?.let { uri ->
                    try {
                        val inputStream = context.contentResolver.openInputStream(uri)
                        val bitmap = BitmapFactory.decodeStream(inputStream)
                        viewModel.postUploadImage(bitmap)
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }
        }
    )

    LaunchedEffect(postUploadImageSuccess) {
        if (postUploadImageSuccess) {
            uploadImageUIModel?.let {
                onPostUploadImageSuccess.invoke(it.imageUrl)
            }
            viewModel.clearValues()
            onDismissRequest.invoke()
        }
    }

    ContactsModalBottomSheet(
        onDismissRequest = onDismissRequest
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ContactsOutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(R.string.contacts_camera_text),
                textColor = contactsBlack950Color(),
                textFontSize = 16.sp,
                containerColor = contactsWhiteColor(),
                contentPadding = PaddingValues(16.dp),
                prefix = {
                    ContactsIcon(
                        painter = painterResource(getCameraIcon()),
                        tint = contactsBlack950Color()
                    )
                },
                onClick = {
                    viewModel.takePhoto(
                        launcher = {
                            takePhotoLauncher.launch(it)
                        }
                    )
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            ContactsOutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(R.string.contacts_gallery_text),
                textColor = contactsBlack950Color(),
                textFontSize = 16.sp,
                containerColor = contactsWhiteColor(),
                contentPadding = PaddingValues(16.dp),
                prefix = {
                    ContactsIcon(
                        painter = painterResource(getGalleryIcon()),
                        tint = contactsBlack950Color()
                    )
                },
                onClick = {
                    viewModel.pickImageFromGallery(
                        launcher = {
                            pickImageFromGalleryLauncher.launch(it)
                        }
                    )
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            ContactsText(
                modifier = Modifier.clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {
                        onDismissRequest.invoke()
                    }
                ),
                text = stringResource(R.string.contacts_cancel_text),
                color = contactsPrimaryBlueColor(),
                fontSize = 16.sp
            )
        }
    }
}