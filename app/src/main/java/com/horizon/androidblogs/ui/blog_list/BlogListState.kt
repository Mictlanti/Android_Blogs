package com.horizon.androidblogs.ui.blog_list

import com.horizon.androidblogs.domain.model.Blog

data class BlogListState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val blogs: List<Blog> = emptyList()
)
