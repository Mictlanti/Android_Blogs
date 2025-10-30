package com.horizon.androidblogs.ui.blog_content

import com.horizon.androidblogs.domain.model.Blog

data class BlogContentState(
    val isLoading: Boolean = false,
    val errorMsg : String? = null,
    val blog : Blog? = null
)
