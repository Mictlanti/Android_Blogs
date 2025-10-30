package com.horizon.androidblogs.data.remote

import com.horizon.androidblogs.data.remote.dto.BlogDto
import com.horizon.androidblogs.domain.util.Result

interface RemoteBlogDataSource {

    suspend fun getAllBlogs(): Result<List<BlogDto>>

    suspend fun fetchBlogContent(url: String) : Result<String>

}