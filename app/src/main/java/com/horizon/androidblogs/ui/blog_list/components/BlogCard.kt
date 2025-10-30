package com.horizon.androidblogs.ui.blog_list.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.horizon.androidblogs.R
import com.horizon.androidblogs.domain.model.Blog

@Composable
fun BlogCard(
    modifier: Modifier = Modifier,
    blog: Blog
) {
    Card(modifier) {
        BlogCardImage(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(2f),
            imageUrl = blog.thumbnailUrl
        )
        Text(
            blog.title,
            modifier = Modifier.padding(10.dp),
            style = MaterialTheme.typography.titleLarge,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun BlogCardImage(
    modifier: Modifier = Modifier,
    imageUrl: String
) {

    val ctx = LocalContext.current
    val imageRequest = ImageRequest
        .Builder(ctx)
        .data(imageUrl)
        .crossfade(enable = true)
        .build()

    Box(modifier) {
        AsyncImage(
            modifier = Modifier.fillMaxSize(),
            model = imageRequest,
            contentDescription = null,
            placeholder = painterResource(R.drawable.img_placeholder),
            contentScale = ContentScale.Crop
        )
    }
}