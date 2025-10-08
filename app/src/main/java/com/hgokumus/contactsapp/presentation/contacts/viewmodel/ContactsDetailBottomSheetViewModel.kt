package com.hgokumus.contactsapp.presentation.contacts.viewmodel

import android.Manifest
import android.content.Intent
import android.provider.ContactsContract
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.core.text.isDigitsOnly
import androidx.lifecycle.viewModelScope
import com.hgokumus.contactsapp.presentation.common.BaseViewModel
import com.hgokumus.contactsapp.core.extensions.safeGet
import com.hgokumus.contactsapp.data.remote.dto.BottomSheetDTO
import com.hgokumus.contactsapp.domain.model.contacts.PutUserRequest
import com.hgokumus.contactsapp.domain.model.contacts.UserUIModel
import com.hgokumus.contactsapp.domain.usecase.contacts.PutUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import androidx.core.net.toUri
import com.hgokumus.contactsapp.domain.usecase.contacts.GetUserUseCase
import com.hgokumus.contactsapp.presentation.contacts.ContactsBottomSheetType

@HiltViewModel
class ContactsDetailBottomSheetViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCase,
    private val putUserUseCase: PutUserUseCase
) : BaseViewModel() {

    val permissions = arrayOf(Manifest.permission.READ_CONTACTS)

    private val _userUIModel = MutableStateFlow<UserUIModel?>(null)
    val userUIModel = _userUIModel.asStateFlow()

    private val _firstNameTextFieldValue = MutableStateFlow(TextFieldValue())
    val firstNameTextFieldValue = _firstNameTextFieldValue.asStateFlow()

    private val _lastNameTextFieldValue = MutableStateFlow(TextFieldValue())
    val lastNameTextFieldValue = _lastNameTextFieldValue.asStateFlow()

    private val _phoneNumberTextFieldValue = MutableStateFlow(TextFieldValue())
    val phoneNumberTextFieldValue = _phoneNumberTextFieldValue.asStateFlow()

    private val _profileImageUrl = MutableStateFlow("")
    val profileImageUrl = _profileImageUrl.asStateFlow()

    private val _isInEditMode = MutableStateFlow(false)
    val isInEditMode = _isInEditMode.asStateFlow()

    private val _isDoneButtonEnabled = MutableStateFlow(false)
    val isDoneButtonEnabled = _isDoneButtonEnabled.asStateFlow()

    private val _putUserSuccess = MutableStateFlow(false)
    val putUserSuccess = _putUserSuccess.asStateFlow()

    private val _permissionsGranted = MutableStateFlow(false)
    val permissionsGranted = _permissionsGranted.asStateFlow()

    fun getUser(
        id: String,
        isInEditMode: Boolean,
        isAddedInContacts: Boolean
    ) = execute(
        action = {
            getUserUseCase.get(id)
        },
        onSuccess = {
            initializeUI(
                userUIModel = it,
                isInEditMode = isInEditMode,
                isAddedInContacts = isAddedInContacts
            )
        }
    )

    fun putUser() = execute(
        action = {
            putUserUseCase.put(
                param = PutUserRequest(
                    id = _userUIModel.value?.id.safeGet(),
                    firstName = _firstNameTextFieldValue.value.text.safeGet(),
                    lastName = _lastNameTextFieldValue.value.text.safeGet(),
                    phoneNumber = _phoneNumberTextFieldValue.value.text.safeGet(),
                    profileImageUrl = _profileImageUrl.value.safeGet(),
                )
            )
        },
        onSuccess = {
            _userUIModel.emit(
                UserUIModel(
                    id = it.id,
                    createdAt = it.createdAt,
                    firstName = it.firstName,
                    lastName = it.lastName,
                    phoneNumber = it.phoneNumber,
                    profileImageUrl = it.profileImageUrl,
                    isAddedInContacts = userUIModel.value?.isAddedInContacts.safeGet()
                )
            )
            _isInEditMode.emit(false)
            _putUserSuccess.emit(true)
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
        checkDoneButtonEnabled()
    }

    fun checkDoneButtonEnabled() = viewModelScope.launch {
        _isDoneButtonEnabled.emit(
            firstNameTextFieldValue.value.text != userUIModel.value?.firstName ||
            lastNameTextFieldValue.value.text != userUIModel.value?.lastName ||
            phoneNumberTextFieldValue.value.text != userUIModel.value?.phoneNumber ||
            profileImageUrl.value != userUIModel.value?.profileImageUrl
        )
    }

    fun clearFields() = viewModelScope.launch {
        _firstNameTextFieldValue.emit(TextFieldValue(userUIModel.value?.firstName.safeGet()))
        _lastNameTextFieldValue.emit(TextFieldValue(userUIModel.value?.lastName.safeGet()))
        _phoneNumberTextFieldValue.emit(TextFieldValue(userUIModel.value?.phoneNumber.safeGet()))
        _profileImageUrl.emit(userUIModel.value?.profileImageUrl.safeGet())
        _putUserSuccess.emit(false)
    }

    fun initializeUI(
        userUIModel: UserUIModel,
        isInEditMode: Boolean,
        isAddedInContacts: Boolean
    ) = viewModelScope.launch {
        _userUIModel.emit(userUIModel.copy(
            isAddedInContacts = isAddedInContacts
        ))
        _isInEditMode.emit(isInEditMode)
        _firstNameTextFieldValue.emit(
            TextFieldValue(
                text = userUIModel.firstName.safeGet(),
                selection = TextRange(userUIModel.firstName.safeGet().length)
            )
        )
        _lastNameTextFieldValue.emit(
            TextFieldValue(
                text = userUIModel.lastName.safeGet(),
                selection = TextRange(userUIModel.lastName.safeGet().length)
            )
        )
        _phoneNumberTextFieldValue.emit(
            TextFieldValue(
                text = userUIModel.phoneNumber.safeGet(),
                selection = TextRange(userUIModel.phoneNumber.safeGet().length)
            )
        )
        _profileImageUrl.emit(userUIModel.profileImageUrl.safeGet())
    }

    fun setIsInEditMode(editMode: Boolean) = viewModelScope.launch {
        _isInEditMode.emit(editMode)
    }

    fun openDeleteContactBottomSheet(id: String) = showBottomSheet(
        BottomSheetDTO(
            show = true,
            type = id,
            fraction = 1f
        )
    )

    fun updatePermissionsStatus(isGranted: Boolean) = viewModelScope.launch {
        _permissionsGranted.emit(isGranted)
    }

    fun addUserToTheContacts() : Intent {
        val intent = Intent(ContactsContract.Intents.SHOW_OR_CREATE_CONTACT).apply {
            data = "tel:${userUIModel.value?.phoneNumber.safeGet()}".toUri()
            putExtra(ContactsContract.Intents.Insert.NAME, "${userUIModel.value?.firstName.safeGet()} ${userUIModel.value?.lastName.safeGet()}")
            putExtra(ContactsContract.Intents.Insert.PHONE, userUIModel.value?.phoneNumber.safeGet())
        }
        return intent
    }

    fun openAddPhotoBottomSheet() = showBottomSheet(
        BottomSheetDTO(
            show = true,
            type = ContactsBottomSheetType.ADD_PHOTO,
            fraction = 1f
        )
    )
}