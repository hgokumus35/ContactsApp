package com.hgokumus.contactsapp.presentation.contacts.viewmodel

import androidx.lifecycle.viewModelScope
import com.hgokumus.contactsapp.presentation.common.BaseViewModel
import com.hgokumus.contactsapp.domain.usecase.contacts.DeleteUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DeleteContactBottomSheetViewModel @Inject constructor(
    private val deleteUserUseCase: DeleteUserUseCase
) : BaseViewModel() {

    private val _deleteUserSuccess = MutableStateFlow(false)
    val deleteUserSuccess = _deleteUserSuccess.asStateFlow()

    fun deleteUser(id: String) = execute(
        action = {
            deleteUserUseCase.delete(id)
        },
        onSuccess = {
            _deleteUserSuccess.emit(true)
        }
    )

    fun clearDeleteUserSuccess() = viewModelScope.launch {
        _deleteUserSuccess.emit(false)
    }
}