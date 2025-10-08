package com.hgokumus.contactsapp.presentation.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hgokumus.contactsapp.data.remote.dto.BottomSheetDTO
import com.hgokumus.contactsapp.utils.Error
import com.hgokumus.contactsapp.utils.NetworkError
import com.hgokumus.contactsapp.utils.Result
import com.hgokumus.contactsapp.utils.onError
import com.hgokumus.contactsapp.utils.onSuccess
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

open class BaseViewModel() : ViewModel() {

    private val _showBottomSheet = MutableStateFlow<BottomSheetDTO?>(null)
    val showBottomSheet = _showBottomSheet.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun showLoading() = viewModelScope.launch {
        _isLoading.emit(true)
    }

    fun hideLoading() = viewModelScope.launch {
        _isLoading.emit(false)
    }

    fun <T> execute(
        action: suspend () -> Result<T, NetworkError>,
        showLoading: Boolean = true,
        showErrorLoading: Boolean = true,
        onSuccess: suspend (T) -> Unit = {},
        onError: suspend (Error) -> Unit = {},
        onComplete: suspend () -> Unit = {}
    ) : Job {
        return this.viewModelScope.launch(IO) {
            if (showLoading) {
                showLoading()
            }

            val result = action.invoke()

            onComplete()
            if (showLoading) {
                hideLoading()
            }

            result.onSuccess {
                onSuccess(it)
            }.onError { error ->
                if (isActive && showErrorLoading) {
                    // showDialog()
                    onError(error)
                }
            }
        }
    }

    fun showBottomSheet(
        bottomSheetDTO: BottomSheetDTO
    ) = viewModelScope.launch {
        _showBottomSheet.emit(bottomSheetDTO)
    }

    fun dismissBottomSheet() = viewModelScope.launch {
        _showBottomSheet.emit(
            BottomSheetDTO(
                show = false
            )
        )
    }
}