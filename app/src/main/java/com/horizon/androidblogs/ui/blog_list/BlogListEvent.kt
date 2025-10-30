package com.horizon.androidblogs.ui.blog_list

import com.horizon.androidblogs.domain.model.Blog

interface BlogListEvent {
    data class Error(val error: String) : BlogListEvent
}