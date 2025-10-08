package com.hgokumus.contactsapp.presentation.contacts.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.hgokumus.contactsapp.R
import com.hgokumus.contactsapp.core.components.ContactsText
import com.hgokumus.contactsapp.ui.theme.contactsBlack900Color
import com.hgokumus.contactsapp.ui.theme.contactsBlack950Color

@Composable
fun AddContactSuccessAnimation() {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.done))

    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = LottieConstants.IterateForever
    )

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        LottieAnimation(
            modifier = Modifier.size(96.dp),
            composition = composition,
            progress = progress
        )

        Spacer(modifier = Modifier.height(24.dp))

        ContactsText(
            text = stringResource(R.string.contacts_all_done_text),
            style = MaterialTheme.typography.headlineMedium,
            color = contactsBlack950Color()
        )

        Spacer(modifier = Modifier.height(4.dp))

        ContactsText(
            text = stringResource(R.string.contacts_new_contact_saved_text),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Medium,
            color = contactsBlack900Color()
        )
    }
}