package com.hgokumus.contactsapp.presentation.contacts.viewmodel

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.MediaStore
import androidx.core.content.FileProvider
import androidx.lifecycle.viewModelScope
import com.hgokumus.contactsapp.presentation.common.BaseViewModel
import com.hgokumus.contactsapp.domain.model.contacts.UploadImageUIModel
import com.hgokumus.contactsapp.domain.usecase.contacts.PostUploadImageUseCase
import com.hgokumus.contactsapp.utils.ResourceProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.ByteArrayOutputStream
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.Objects
import javax.inject.Inject

@HiltViewModel
class AddPhotoBottomSheetViewModel @Inject constructor(
    private val resourceProvider: ResourceProvider,
    private val postUploadImageUseCase: PostUploadImageUseCase
) : BaseViewModel() {

    private val _uploadImageUIModel = MutableStateFlow<UploadImageUIModel?>(null)
    val uploadImageUIModel = _uploadImageUIModel.asStateFlow()

    private val _postUploadImageSuccess = MutableStateFlow(false)
    val postUploadImageSuccess = _postUploadImageSuccess.asStateFlow()

    private var photoFile: File? = null

    fun postUploadImage(
        bitmapImage: Bitmap
    ) = execute(
        action = {
            postUploadImageUseCase.post(
                bitmapToMultipartPart(
                    bitmapImage
                )
            )
        },
        onSuccess = {
            _uploadImageUIModel.emit(it)
            _postUploadImageSuccess.emit(true)
        }
    )

    fun takePhoto(launcher: (Uri) -> Unit) {
        val file = createImageFile()
        val uri = FileProvider.getUriForFile(
            Objects.requireNonNull(resourceProvider.getContext()),
            "${resourceProvider.getContext().packageName}.fileprovider",
            file
        )
        photoFile = file
        launcher.invoke(uri)
    }

    fun createImageFile(): File {
        val timeStamp: String = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        return File.createTempFile(
            "JPEG_${timeStamp}_",
            ".jpg",
            resourceProvider.getContext().getExternalFilesDir(null)
        )
    }

    fun pickImageFromGallery(
        launcher: (Intent) -> Unit
    ) {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        launcher.invoke(intent)
    }

    fun processTakePhotoResult() = viewModelScope.launch {
        val file = photoFile ?: return@launch
        val uri = FileProvider.getUriForFile(
            Objects.requireNonNull(resourceProvider.getContext()),
            "${resourceProvider.getContext().packageName}.fileprovider",
            file
        )
        val inputStream = resourceProvider.getContext().contentResolver.openInputStream(uri)
        val bitmap = BitmapFactory.decodeStream(inputStream)

        postUploadImage(bitmap)
    }

    private fun bitmapToMultipartPart(
        bitmap: Bitmap?
    ) : MultipartBody.Part {
        val outputStream = ByteArrayOutputStream()
        bitmap?.compress(Bitmap.CompressFormat.JPEG, 50, outputStream)
        val requestBody = RequestBody.create("image/jpeg".toMediaType(), outputStream.toByteArray())
        return MultipartBody.Part.createFormData("image", "image.jpg", requestBody)
    }

    fun clearValues() = viewModelScope.launch {
        _uploadImageUIModel.emit(null)
        _postUploadImageSuccess.emit(false)
    }
}