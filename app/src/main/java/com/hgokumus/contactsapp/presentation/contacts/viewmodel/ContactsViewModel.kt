package com.hgokumus.contactsapp.presentation.contacts.viewmodel

import android.Manifest
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.viewModelScope
import com.hgokumus.contactsapp.presentation.common.BaseViewModel
import com.hgokumus.contactsapp.core.extensions.isAddedInContacts
import com.hgokumus.contactsapp.core.extensions.safeGet
import com.hgokumus.contactsapp.data.local.entity.SearchUserEntity
import com.hgokumus.contactsapp.data.remote.dto.BottomSheetDTO
import com.hgokumus.contactsapp.domain.model.contacts.GetAllUsersUIModel
import com.hgokumus.contactsapp.domain.model.contacts.UserUIModel
import com.hgokumus.contactsapp.domain.usecase.contacts.DeleteAllSearchItemsUseCase
import com.hgokumus.contactsapp.domain.usecase.contacts.DeleteSearchItemUseCase
import com.hgokumus.contactsapp.domain.usecase.contacts.GetAllUsersUseCase
import com.hgokumus.contactsapp.domain.usecase.contacts.GetSearchHistoryUseCase
import com.hgokumus.contactsapp.domain.usecase.contacts.InsertOrUpdateSearchItemUseCase
import com.hgokumus.contactsapp.presentation.contacts.ContactsBottomSheetType
import com.hgokumus.contactsapp.utils.ResourceProvider
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class ContactsViewModel @Inject constructor(
    private val resourceProvider: ResourceProvider,
    private val getAllUsersUseCase: GetAllUsersUseCase,
    private val getSearchHistoryUseCase: GetSearchHistoryUseCase,
    private val insertOrUpdateSearchItemUseCase: InsertOrUpdateSearchItemUseCase,
    private val deleteSearchItemUseCase: DeleteSearchItemUseCase,
    private val deleteAllSearchItemsUseCase: DeleteAllSearchItemsUseCase
) : BaseViewModel() {

    val permissions = arrayOf(Manifest.permission.READ_CONTACTS)

    private val _getAllUsersResponse = MutableStateFlow<GetAllUsersUIModel?>(null)
    val getAllUsersResponse = _getAllUsersResponse.asStateFlow()

    private val tempGetAllUsersResponse = MutableStateFlow<GetAllUsersUIModel?>(null)

    private val _allTopNameMatchesList = MutableStateFlow<List<UserUIModel>?>(null)
    val allTopNameMatchesList = _allTopNameMatchesList.asStateFlow()

    private val _getSearchHistoryResponse = MutableStateFlow<List<SearchUserEntity>?>(null)
    val getSearchHistoryResponse = _getSearchHistoryResponse.asStateFlow()

    private val _searchTextFieldValue = MutableStateFlow(TextFieldValue())
    val searchTextFieldValue = _searchTextFieldValue.asStateFlow()

    private val _getAllUsersSuccess = MutableStateFlow(false)
    val getAllUsersSuccess = _getAllUsersSuccess.asStateFlow()

    private val _postUserSuccess = MutableStateFlow(false)
    val postUserSuccess = _postUserSuccess.asStateFlow()

    private val _permissionsGranted = MutableStateFlow(false)
    val permissionsGranted = _permissionsGranted.asStateFlow()

    private val _isInSearchMode = MutableStateFlow(false)
    val isInSearchMode = _isInSearchMode.asStateFlow()

    private var searchJob: Job? = null

    fun getAllUsers() = execute(
        action = {
            _getAllUsersSuccess.emit(false)
            getAllUsersUseCase.get()
        },
        onSuccess = {
            _getAllUsersResponse.emit(it)
            tempGetAllUsersResponse.emit(it)
            emitTopNameMatches()
            _getAllUsersSuccess.emit(true)
        }
    )

    fun getSearchHistory() = viewModelScope.launch {
        _getSearchHistoryResponse.emit(getSearchHistoryUseCase.getSearchHistory())
    }

    fun insertOrUpdateSearchItem() = viewModelScope.launch {
        insertOrUpdateSearchItemUseCase.insertOrUpdateSearchItem(
            item = SearchUserEntity(
                searchText = searchTextFieldValue.value.text
            )
        )
        getSearchHistory()
    }

    fun deleteSearchItem(id: Int) = viewModelScope.launch {
        deleteSearchItemUseCase.deleteSearchItemById(id)
        getSearchHistory()
    }

    fun deleteAllSearchItems() = viewModelScope.launch {
        deleteAllSearchItemsUseCase.deleteAllSearchItems()
        getSearchHistory()
    }

    fun emitTopNameMatches() = viewModelScope.launch {
        updateAllUsersResponseForIsAddedInContacts()
        val updatedUsers = tempGetAllUsersResponse.value?.users?.values?.flatten()?.filter { user ->
            user.firstName.lowercase(Locale.forLanguageTag("TR")).trim()
                .contains(searchTextFieldValue.value.text.lowercase(Locale.forLanguageTag("TR")))
        }

        _allTopNameMatchesList.emit(updatedUsers)
    }

    fun updateSearchTextFieldValue(
        searchValue: TextFieldValue
    ) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            if (searchValue.text.isEmpty()) {
                _searchTextFieldValue.emit(TextFieldValue())
                emitTopNameMatches()
            } else {
                _searchTextFieldValue.emit(searchValue)
                emitTopNameMatches()
            }
        }
    }

    fun updateSearchMode(updateValue: Boolean) = viewModelScope.launch {
        _isInSearchMode.emit(updateValue)
    }

    fun setPostUserSuccess(success: Boolean) = viewModelScope.launch {
        _postUserSuccess.emit(success)
    }

    fun openAddContactBottomSheet() = showBottomSheet(
        BottomSheetDTO(
            show = true,
            type = ContactsBottomSheetType.ADD_CONTACT,
            fraction = 1f
        )
    )

    fun openDeleteContactBottomSheet(id: String) = showBottomSheet(
        BottomSheetDTO(
            show = true,
            type = id,
            fraction = 1f
        )
    )

    fun openContactDetailBottomSheet(
        userUIModel: UserUIModel
    ) = showBottomSheet(
        BottomSheetDTO(
            show = true,
            type = userUIModel,
            fraction = 1f
        )
    )

    fun updateAllUsersResponseForIsAddedInContacts() = viewModelScope.launch {
        val updatedMap = getAllUsersResponse.value?.users?.mapValues { entry ->
            entry.value.map { user ->
                user.copy(
                    isAddedInContacts = resourceProvider.getContext().isAddedInContacts(user.phoneNumber.safeGet())
                )
            }
        } ?: emptyMap()

        _getAllUsersResponse.emit(
            getAllUsersResponse.value?.copy(
                users = updatedMap
            )
        )
        tempGetAllUsersResponse.emit(
            getAllUsersResponse.value?.copy(
                users = updatedMap
            )
        )
    }

    fun updatePermissionsStatus(isGranted: Boolean) = viewModelScope.launch {
        _permissionsGranted.emit(isGranted)
    }
}