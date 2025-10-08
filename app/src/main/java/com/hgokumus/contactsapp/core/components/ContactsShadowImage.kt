package com.hgokumus.contactsapp.core.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import androidx.palette.graphics.Palette
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.hgokumus.contactsapp.R

@Composable
fun ContactsShadowImage(
    imageUrl: String
) {
    val context = LocalContext.current
    var dominantColor by remember { mutableStateOf(Color.Transparent) }
    Box {
        Box(
            modifier = Modifier
                .size(96.dp)
                .dropShadow(
                    shape = CircleShape,
                    shadow = Shadow(
                        radius = 10.dp,
                        spread = 6.dp,
                        color = dominantColor,
                        offset = DpOffset(x = 0.dp, 0.dp)
                    )
                )
                .align(Alignment.Center)
                .clip(CircleShape)
        ) {
            AsyncImage(
                modifier = Modifier.size(96.dp),
                model = ImageRequest.Builder(LocalContext.current)
                    .data(imageUrl)
                    .allowHardware(false) // required for Palette
                    .listener(
                        onSuccess = { _, result ->
                            val bmp = result.drawable.toBitmap()
                            Palette.from(bmp).generate { palette ->
                                palette?.let {
                                    dominantColor = Color(it.getDominantColor(context.getColor(R.color.black)))
                                }
                            }
                        }
                    )
                    .build(),
                contentDescription = null,
                contentScale = ContentScale.Crop
            )
        }
    }
}