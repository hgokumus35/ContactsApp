package com.hgokumus.contactsapp.presentation.contacts.viewmodel

import androidx.compose.ui.text.input.TextFieldValue
import androidx.core.text.isDigitsOnly
import androidx.lifecycle.viewModelScope
import com.hgokumus.contactsapp.presentation.common.BaseViewModel
import com.hgokumus.contactsapp.data.remote.dto.BottomSheetDTO
import com.hgokumus.contactsapp.domain.model.contacts.PostUserRequest
import com.hgokumus.contactsapp.domain.usecase.contacts.PostUserUseCase
import com.hgokumus.contactsapp.presentation.contacts.ContactsBottomSheetType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddContactBottomSheetViewModel @Inject constructor(
    private val postUserUseCase: PostUserUseCase
) : BaseViewModel() {

    private val _firstNameTextFieldValue = MutableStateFlow(TextFieldValue())
    val firstNameTextFieldValue = _firstNameTextFieldValue.asStateFlow()

    private val _lastNameTextFieldValue = MutableStateFlow(TextFieldValue())
    val lastNameTextFieldValue = _lastNameTextFieldValue.asStateFlow()

    private val _phoneNumberTextFieldValue = MutableStateFlow(TextFieldValue())
    val phoneNumberTextFieldValue = _phoneNumberTextFieldValue.asStateFlow()

    private val _profileImageUrl = MutableStateFlow("")
    val profileImageUrl = _profileImageUrl.asStateFlow()

    private val _isDoneButtonEnabled = MutableStateFlow(false)
    val isDoneButtonEnabled = _isDoneButtonEnabled.asStateFlow()

    private val _postUserSuccess = MutableStateFlow(false)
    val postUserSuccess = _postUserSuccess.asStateFlow()

    fun postUser() = execute(
        action = {
            postUserUseCase.post(
                PostUserRequest(
                    firstName = _firstNameTextFieldValue.value.text.trim(),
                    lastName = _lastNameTextFieldValue.value.text.trim(),
                    phoneNumber = _phoneNumberTextFieldValue.value.text.trim(),
                    profileImageUrl = ""
                )
            )
        },
        onSuccess = {
            _postUserSuccess.emit(true)
        }
    )

    fun updateFirstNameTextFieldValue(
        value: TextFieldValue
    ) = viewModelScope.launch {
        _firstNameTextFieldValue.emit(value)
        checkDoneButtonEnabled()
    }

    fun updateLastNameTextFieldValue(
        value: TextFieldValue
    ) = viewModelScope.launch {
        _lastNameTextFieldValue.emit(value)
        checkDoneButtonEnabled()
    }

    fun updatePhoneNumberTextFieldValue(
        value: TextFieldValue
    ) = viewModelScope.launch {
        if (value.text.isDigitsOnly()) {
            _phoneNumberTextFieldValue.emit(value)
            checkDoneButtonEnabled()
        }
    }

    fun updateProfileImageUrl(imageUrl: String) = viewModelScope.launch {
        _profileImageUrl.emit(imageUrl)
    }

    fun checkDoneButtonEnabled() = viewModelScope.launch {
        _isDoneButtonEnabled.emit(
            phoneNumberTextFieldValue.value.text.isNotEmpty() &&
            firstNameTextFieldValue.value.text.isNotEmpty()
        )
    }

    fun clearAllFields() = viewModelScope.launch {
        _firstNameTextFieldValue.emit(TextFieldValue())
        _lastNameTextFieldValue.emit(TextFieldValue())
        _phoneNumberTextFieldValue.emit(TextFieldValue())
        _profileImageUrl.emit("")
        _isDoneButtonEnabled.emit(false)
        _postUserSuccess.emit(false)
    }

    fun openAddPhotoBottomSheet() = showBottomSheet(
        BottomSheetDTO(
            show = true,
            type = ContactsBottomSheetType.ADD_PHOTO,
            fraction = 1f
        )
    )
}