package com.horizon.androidblogs.ui.blog_list

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.horizon.androidblogs.ui.blog_list.components.BlogCard
import com.horizon.androidblogs.ui.common_component.ShimmerEffect
import kotlinx.coroutines.flow.Flow

@Composable
fun BlogListScreen(
    state: BlogListState,
    event: Flow<BlogListEvent>,
    onBlogCardClick: (id: Int) -> Unit
) {

    LaunchedEffect(Unit) {
        event.collect { event ->
            when (event) {
                is BlogListEvent.Error -> {
                    
                }
            }
        }
    }

    Column {
        BlogListTopBar()
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 300.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(15.dp),
            modifier = Modifier.padding(10.dp)
        ) {
            if(state.isLoading) {
                items(count = 3) {
                    ShimmerEffect(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .fillMaxWidth()
                            .height(250.dp)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                    )
                }
            } else {
                items(state.blogs) { blog ->
                    BlogCard(
                        modifier = Modifier
                            .clickable { onBlogCardClick(blog.id) },
                        blog = blog
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BlogListTopBar(modifier: Modifier = Modifier) {
    TopAppBar(
        modifier = modifier,
        title = { Text("Android Blogs") }
    )
}