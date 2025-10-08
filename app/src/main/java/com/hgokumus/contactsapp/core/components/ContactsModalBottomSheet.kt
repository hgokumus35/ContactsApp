package com.hgokumus.contactsapp.core.components

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hgokumus.contactsapp.ui.theme.contactsWhiteColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactsModalBottomSheet(
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    onDismissRequest: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    ModalBottomSheet(
        modifier = Modifier.wrapContentSize(),
        sheetState = sheetState,
        shape = RoundedCornerShape(
            topStart = 25.dp,
            topEnd = 25.dp
        ),
        containerColor = contactsWhiteColor(),
        dragHandle = null,
        onDismissRequest = onDismissRequest,
        content = {
            content()
        }
    )
}