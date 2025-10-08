package com.hgokumus.contactsapp.presentation.contacts.ui

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hgokumus.contactsapp.R
import com.hgokumus.contactsapp.core.components.ContactsAsyncCacheImage
import com.hgokumus.contactsapp.core.components.ContactsDisposableEffect
import com.hgokumus.contactsapp.core.components.ContactsIcon
import com.hgokumus.contactsapp.core.components.ContactsSearchOutlinedTextFieldValue
import com.hgokumus.contactsapp.core.components.ContactsSwipeableRowItem
import com.hgokumus.contactsapp.core.components.ContactsText
import com.hgokumus.contactsapp.core.components.ContactsToastMessage
import com.hgokumus.contactsapp.core.components.ContactsToastType
import com.hgokumus.contactsapp.core.extensions.safeGet
import com.hgokumus.contactsapp.data.local.entity.SearchUserEntity
import com.hgokumus.contactsapp.data.remote.dto.BottomSheetDTO
import com.hgokumus.contactsapp.domain.model.contacts.GetAllUsersUIModel
import com.hgokumus.contactsapp.domain.model.contacts.UserUIModel
import com.hgokumus.contactsapp.ui.getAddIcon
import com.hgokumus.contactsapp.ui.getCloseIcon
import com.hgokumus.contactsapp.ui.getDeleteIcon
import com.hgokumus.contactsapp.ui.getEditIcon
import com.hgokumus.contactsapp.ui.getPhoneIcon
import com.hgokumus.contactsapp.ui.getSearchNotFoundIcon
import com.hgokumus.contactsapp.presentation.contacts.ContactsBottomSheetType
import com.hgokumus.contactsapp.presentation.contacts.viewmodel.ContactsViewModel
import com.hgokumus.contactsapp.ui.theme.contactsBlack300Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack500Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack50Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack900Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack950Color
import com.hgokumus.contactsapp.ui.theme.contactsGray700Color
import com.hgokumus.contactsapp.ui.theme.contactsLightBlueColor
import com.hgokumus.contactsapp.ui.theme.contactsPrimaryBlueColor
import com.hgokumus.contactsapp.ui.theme.contactsRedColor
import com.hgokumus.contactsapp.ui.theme.contactsWhiteColor
import kotlinx.coroutines.delay

@Composable
fun ContactsScreen() {

    val viewModel = hiltViewModel<ContactsViewModel>()

    val context = LocalContext.current

    val getAllUsersResponse: GetAllUsersUIModel? by viewModel.getAllUsersResponse.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val getSearchHistoryResponse: List<SearchUserEntity>? by viewModel.getSearchHistoryResponse.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val allTopNameMatchesList: List<UserUIModel>? by viewModel.allTopNameMatchesList.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val searchTextFieldValue: TextFieldValue by viewModel.searchTextFieldValue.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val isInSearchMode: Boolean by viewModel.isInSearchMode.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val getAllUsersSuccess: Boolean by viewModel.getAllUsersSuccess.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val postUserSuccess: Boolean by viewModel.postUserSuccess.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val permissionsGranted: Boolean by viewModel.permissionsGranted.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    val showBottomSheet: BottomSheetDTO? by viewModel.showBottomSheet.collectAsStateWithLifecycle(
        lifecycle = LocalLifecycleOwner.current.lifecycle
    )

    var isSearchFocused by remember { mutableStateOf(false) }

    var showToast by remember { mutableStateOf(false) }

    var toastMessage by remember { mutableStateOf("") }

    val permissionsLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        val isGranted = result.all { it.value }
        viewModel.updatePermissionsStatus(isGranted)
    }

    LaunchedEffect(permissionsGranted) {
        if (permissionsGranted) {
            viewModel.updateAllUsersResponseForIsAddedInContacts()
        } else {
            permissionsLauncher.launch(viewModel.permissions)
        }
    }

    ContactsDisposableEffect(
        lifecycleOwner = LocalLifecycleOwner.current,
        onCreate = {
            viewModel.getAllUsers()
        }
    )

    LaunchedEffect(getAllUsersSuccess) {
        if (getAllUsersSuccess) {
            if (permissionsGranted) {
                viewModel.updateAllUsersResponseForIsAddedInContacts()
            } else {
                permissionsLauncher.launch(viewModel.permissions)
            }
        }
    }

    LaunchedEffect(postUserSuccess) {
        delay(5000L)
        viewModel.setPostUserSuccess(false)
    }

    showBottomSheet?.let { bottomSheet ->
        if (bottomSheet.show.safeGet()) {
            when (bottomSheet.type) {
                ContactsBottomSheetType.ADD_CONTACT -> {
                    AddContactBottomSheet(
                        onDismissRequest = {
                            viewModel.dismissBottomSheet()
                        },
                        onPostUserSuccess = {
                            viewModel.setPostUserSuccess(true)
                            viewModel.getAllUsers()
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
                            showToast = true
                            toastMessage = context.getString(R.string.contacts_user_is_deleted_text)
                            viewModel.getAllUsers()
                        }
                    )
                }
                is UserUIModel -> {
                    ContactsDetailBottomSheet(
                        userUIModel = bottomSheet.type,
                        onDismissRequest = {
                            viewModel.dismissBottomSheet()
                        },
                        onPutUserSuccess = {
                            viewModel.dismissBottomSheet()
                            showToast = true
                            toastMessage = context.getString(R.string.contacts_user_is_updated_text)
                            viewModel.getAllUsers()
                        },
                        onDeleteUserSuccess = {
                            showToast = true
                            toastMessage = context.getString(R.string.contacts_user_is_deleted_text)
                            viewModel.getAllUsers()
                        },
                        onContactAddSuccess = {
                            showToast = true
                            toastMessage = context.getString(R.string.contacts_user_is_added_to_your_phone_text)
                            viewModel.getAllUsers()
                        }
                    )
                }
            }
        }
    }

    if (postUserSuccess) {
        AddContactSuccessAnimation()
    }

    AnimatedVisibility(!postUserSuccess) {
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
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentSize(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ContactsText(
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {
                            showToast = true
                        }
                    ),
                    text = stringResource(R.string.contacts_contacts_text),
                    style = MaterialTheme.typography.headlineLarge,
                    color = contactsBlack950Color()
                )

                Spacer(modifier = Modifier.weight(1f))

                ContactsIcon(
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {
                            viewModel.openAddContactBottomSheet()
                        }
                    ),
                    painter = painterResource(getAddIcon())
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            ContactsSearchOutlinedTextFieldValue(
                modifier = Modifier.onFocusChanged { focusState ->
                    isSearchFocused = focusState.isFocused
                    if (focusState.isFocused) {
                        viewModel.updateSearchMode(true)
                        viewModel.getSearchHistory()
                    } else {
                        if (searchTextFieldValue.text.isEmpty()) {
                            viewModel.updateSearchMode(false)
                        }
                    }
                },
                searchValue = searchTextFieldValue,
                updateSearchValue = {
                    viewModel.updateSearchTextFieldValue(it)
                },
                placeHolderText = stringResource(R.string.contacts_search_placeholder_text),
                leadingIconTintColor = if (isSearchFocused) contactsBlack950Color() else contactsBlack300Color(),
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Search
                ),
                onSearchClick = {
                    viewModel.insertOrUpdateSearchItem()
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (isInSearchMode) {
                AnimatedVisibility(searchTextFieldValue.text.isEmpty()) {
                    getSearchHistoryResponse?.let { response ->
                        ContactsSearchHistoryScreen(
                            getSearchHistoryResponse = response,
                            onRowClick = { searchText ->
                                viewModel.updateSearchTextFieldValue(
                                    TextFieldValue(
                                        text = searchText,
                                        selection = TextRange(searchText.length)
                                    )
                                )
                                viewModel.insertOrUpdateSearchItem()
                            },
                            onDeleteClick = { searchHistoryId ->
                                viewModel.deleteSearchItem(searchHistoryId)
                            },
                            onDeleteAllClick = {
                                viewModel.deleteAllSearchItems()
                            }
                        )
                    }
                }

                AnimatedVisibility(allTopNameMatchesList?.isNotEmpty() == true && searchTextFieldValue.text.isNotEmpty()) {
                    allTopNameMatchesList?.let { list ->
                        ContactsTopNameMatchesCardView(
                            allTopNameMatchesList = list,
                            onRowClick = { user, isInEditMode ->
                                viewModel.openContactDetailBottomSheet(
                                    userUIModel = user.copy(
                                        isInEditMode = isInEditMode
                                    )
                                )
                            },
                            onDeleteClick = { id ->
                                viewModel.openDeleteContactBottomSheet(id)
                            }
                        )
                    }
                }

                AnimatedVisibility(allTopNameMatchesList?.isNotEmpty() == false) {
                    ContactsNoSearchResultsScreen()
                }
            } else {
                AnimatedVisibility(!getAllUsersResponse?.users?.entries.isNullOrEmpty()) {
                    Column {
                        getAllUsersResponse?.users?.entries?.toList()?.forEach { (key, value) ->
                            ContactsCardView(
                                startingLetter = key.toString(),
                                users = value,
                                onRowClick = { user, isInEditMode ->
                                    viewModel.openContactDetailBottomSheet(
                                        userUIModel = user.copy(
                                            isInEditMode = isInEditMode
                                        )
                                    )
                                },
                                onDeleteClick = { id ->
                                    viewModel.openDeleteContactBottomSheet(id)
                                }
                            )

                            Spacer(modifier = Modifier.height(24.dp))
                        }
                    }
                }

                AnimatedVisibility(getAllUsersResponse?.users?.entries.isNullOrEmpty()) {
                    NoContactsScreen(
                        onAddContactClick = {
                            viewModel.openAddContactBottomSheet()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ContactsCardView(
    startingLetter: String,
    users: List<UserUIModel>? = null,
    onRowClick: (UserUIModel, Boolean) -> Unit,
    onDeleteClick: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = contactsWhiteColor()
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            ContactsText(
                text = startingLetter,
                style = MaterialTheme.typography.titleMedium,
                color = contactsBlack300Color()
            )

            Spacer(modifier = Modifier.height(8.dp))

            HorizontalDivider(
                thickness = 1.dp,
                color = contactsBlack50Color()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
            ) {
                users?.forEachIndexed { index, user ->
                    ContactsCardViewRowItem(
                        startingLetter = user.firstName.first().uppercase(),
                        userUIModel = user,
                        onRowClick = { isInEditMode ->
                            onRowClick.invoke(user, isInEditMode)
                        },
                        onDeleteClick = {
                            onDeleteClick.invoke(user.id)
                        }
                    )

                    if (users.lastIndex != index) {
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = contactsBlack50Color()
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ContactsCardViewRowItem(
    startingLetter: String,
    userUIModel: UserUIModel,
    onRowClick: (Boolean) -> Unit,
    onDeleteClick: () -> Unit
) {
    ContactsSwipeableRowItem(
        modifier = Modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = rememberRipple(bounded = false),
            onClick = {
                onRowClick.invoke(false)
            }
        ),
        isRevealed = false,
        actions = {
            Card(
                shape = RectangleShape,
                colors = CardDefaults.cardColors().copy(
                    contentColor = contactsWhiteColor(),
                    containerColor = contactsWhiteColor()
                )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .background(contactsPrimaryBlueColor()),
                        contentAlignment = Alignment.Center
                    ) {
                        ContactsIcon(
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null,
                                    onClick = {
                                        onRowClick.invoke(true)
                                    }
                                ),
                            painter = painterResource(getEditIcon())
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .background(contactsRedColor())
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onDeleteClick
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        ContactsIcon(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            painter = painterResource(getDeleteIcon())
                        )
                    }
                }
            }
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(contactsWhiteColor())
                .padding(
                    horizontal = 4.dp,
                    vertical = 12.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AnimatedVisibility(userUIModel.profileImageUrl.isEmpty()) {
                Box {
                    Box(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .clip(CircleShape)
                            .size(40.dp)
                            .background(contactsLightBlueColor()),
                        contentAlignment = Alignment.Center
                    ) {
                        ContactsText(
                            text = startingLetter,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = contactsPrimaryBlueColor()
                        )
                    }

                    if (userUIModel.isAddedInContacts) {
                        ContactsIcon(
                            modifier = Modifier.align(Alignment.BottomEnd),
                            painter = painterResource(getPhoneIcon())
                        )
                    }
                }
            }

            AnimatedVisibility(userUIModel.profileImageUrl.isNotEmpty()) {
                Box {
                    ContactsAsyncCacheImage(
                        imageData = userUIModel.profileImageUrl,
                        size = 40.dp
                    )

                    if (userUIModel.isAddedInContacts) {
                        ContactsIcon(
                            modifier = Modifier.align(Alignment.BottomEnd),
                            painter = painterResource(getPhoneIcon())
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Column {
                ContactsText(
                    text = userUIModel.firstName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = contactsBlack900Color()
                )

                Spacer(modifier = Modifier.height(4.dp))

                ContactsText(
                    text = if (userUIModel.phoneNumber.isNotEmpty()) "+${userUIModel.phoneNumber}" else "",
                    style = MaterialTheme.typography.bodyMedium,
                    color = contactsBlack500Color()
                )
            }
        }
    }
}

@Composable
fun ContactsSearchHistoryScreen(
    getSearchHistoryResponse: List<SearchUserEntity>,
    onRowClick: (String) -> Unit,
    onDeleteClick: (Int) -> Unit,
    onDeleteAllClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ContactsText(
                text = stringResource(R.string.contacts_search_history_text),
                style = MaterialTheme.typography.titleMedium,
                color = contactsBlack300Color()
            )

            Spacer(modifier = Modifier.weight(1f))

            AnimatedVisibility(getSearchHistoryResponse.isNotEmpty()) {
                ContactsText(
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {
                            onDeleteAllClick.invoke()
                        }
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    text = stringResource(R.string.contacts_clear_all_text),
                    color = contactsPrimaryBlueColor()
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        AnimatedVisibility(getSearchHistoryResponse.isNotEmpty()) {
            ContactsSearchHistoryCardView(
                getSearchHistoryResponse = getSearchHistoryResponse,
                onRowClick = onRowClick,
                onDeleteClick = onDeleteClick
            )
        }
    }
}

@Composable
fun ContactsSearchHistoryCardView(
    getSearchHistoryResponse: List<SearchUserEntity>,
    onRowClick: (String) -> Unit,
    onDeleteClick: (Int) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = contactsWhiteColor()
        )
    ) {
        Column(
            modifier = Modifier.padding(vertical = 4.dp)
        ) {
            getSearchHistoryResponse.forEachIndexed { index, response ->
                ContactsSearchHistoryCardRowItem(
                    searchHistoryText = response.searchText,
                    onRowClick = {
                        onRowClick.invoke(response.searchText)
                    },
                    onDeleteClick = {
                        onDeleteClick.invoke(response.searchHistoryId)
                    }
                )

                if (getSearchHistoryResponse.lastIndex != index) {
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        color = contactsBlack50Color(),
                        thickness = 1.dp
                    )
                }
            }
        }
    }
}

@Composable
fun ContactsSearchHistoryCardRowItem(
    searchHistoryText: String,
    onRowClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onRowClick
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ContactsIcon(
            modifier = Modifier.clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = {
                    onDeleteClick.invoke()
                }
            ),
            painter = painterResource(getCloseIcon())
        )

        Spacer(modifier = Modifier.width(8.dp))

        ContactsText(
            text = searchHistoryText,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Normal,
            color = contactsGray700Color()
        )
    }
}

@Composable
fun ContactsTopNameMatchesCardView(
    allTopNameMatchesList: List<UserUIModel>,
    onRowClick: (UserUIModel, Boolean) -> Unit,
    onDeleteClick: (String) -> Unit
) {
    ContactsCardView(
        startingLetter = stringResource(R.string.contacts_search_top_name_matches_text),
        users = allTopNameMatchesList,
        onRowClick = onRowClick,
        onDeleteClick = onDeleteClick
    )
}

@Composable
fun ContactsNoSearchResultsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        ContactsIcon(
            modifier = Modifier.size(96.dp),
            painter = painterResource(getSearchNotFoundIcon())
        )

        Spacer(modifier = Modifier.height(8.dp))

        ContactsText(
            text = stringResource(R.string.contacts_no_results_text),
            style = MaterialTheme.typography.headlineMedium,
            color = contactsBlack950Color()
        )

        Spacer(modifier = Modifier.height(8.dp))

        ContactsText(
            text = stringResource(R.string.contacts_no_contacts_info_text),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Medium,
            color = contactsBlack900Color()
        )
    }
}