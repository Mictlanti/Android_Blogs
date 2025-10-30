package com.horizon.androidblogs.domain.repository

import com.horizon.androidblogs.domain.model.Blog
import com.horizon.androidblogs.domain.util.Result

interface BlogRepository {

    suspend fun getAllBlogs() : Result<List<Blog>>

    suspend fun getBlogById(blogId: Int) : Result<Blog>

}