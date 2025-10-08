package com.hgokumus.contactsapp.core.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.disk.DiskCache
import coil.request.CachePolicy
import coil.request.ImageRequest

@Composable
fun ContactsAsyncCacheImage(
    modifier: Modifier = Modifier,
    imageData: Any,
    size: Dp = 24.dp,
    diskCachePolicy: CachePolicy = CachePolicy.ENABLED,
    memoryCachePolicy: CachePolicy = CachePolicy.ENABLED,
    shape: Shape = CircleShape,
    contentScale: ContentScale = ContentScale.Crop
) {
    val context = LocalContext.current
    val imageLoader = remember {
        ImageLoader.Builder(context)
            .diskCache {
                DiskCache.Builder()
                    .directory(context.cacheDir.resolve("image_cache"))
                    .maxSizePercent(0.02)
                    .build()
            }
            .build()
    }

    AsyncImage(
        modifier = modifier
            .size(size)
            .clip(shape),
        model = ImageRequest.Builder(context)
            .data(imageData)
            .diskCachePolicy(diskCachePolicy)
            .memoryCachePolicy(memoryCachePolicy)
            .build(),
        imageLoader = imageLoader,
        contentScale = contentScale,
        contentDescription = null
    )
}