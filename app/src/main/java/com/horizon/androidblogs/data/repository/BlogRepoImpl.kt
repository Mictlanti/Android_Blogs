package com.horizon.androidblogs.data.repository

import com.horizon.androidblogs.data.local.BlogDao
import com.horizon.androidblogs.data.local.entity.BlogContentEntity
import com.horizon.androidblogs.data.mapper.toBlog
import com.horizon.androidblogs.data.mapper.toBlogEntityList
import com.horizon.androidblogs.data.mapper.toBlogList
import com.horizon.androidblogs.data.remote.RemoteBlogDataSource
import com.horizon.androidblogs.domain.model.Blog
import com.horizon.androidblogs.domain.repository.BlogRepository
import com.horizon.androidblogs.domain.util.Result

class BlogRepoImpl(
    private val remoteBlogDataSource: RemoteBlogDataSource,
    private val localBlogDataSource : BlogDao
) : BlogRepository {

    override suspend fun getAllBlogs(): Result<List<Blog>> {
        return when (val remoteBlogsResult = remoteBlogDataSource.getAllBlogs()) {
            is Result.Success -> {
                remoteBlogsResult.data?.let {
                    localBlogDataSource.deleteAllBlogs()
                    localBlogDataSource.insertAllBlogs(it.toBlogEntityList())
                    Result.Success(data = it.toBlogList())
                } ?: Result.Error(msg = "No data available")
            }

            is Result.Error -> {
                val localBlogs = localBlogDataSource.getAllBlogs()
                if(localBlogs.isNotEmpty()) {
                    Result.Error(
                        data = localBlogs.toBlogList(),
                        msg = remoteBlogsResult.msg ?: "Failed to fetch"
                    )
                } else {
                    Result.Error(
                        msg = remoteBlogsResult.msg ?: "Failed to fetch and not data available"
                    )
                }
            }
        }
    }

    override suspend fun getBlogById(blogId: Int): Result<Blog> {
        val blogEntity = localBlogDataSource.getBlogById(blogId) ?: return Result.Error(msg = "Blog not found in local Database")
        val contentResult = remoteBlogDataSource.fetchBlogContent(blogEntity.contentUrl)
        return when(contentResult) {
            is Result.Success<*> -> {
                val blogContentEntity = BlogContentEntity(
                    blogId = blogId,
                    content = contentResult.data ?: ""
                )
                localBlogDataSource.insertBlogContent(blogContentEntity)
                Result.Success(data = blogEntity.toBlog(contentResult.data))
            }
            is Result.Error<*> ->  {
                val contentEntity = localBlogDataSource.getBlogContent(blogId)
                if(contentEntity != null) {
                    Result.Success(data = blogEntity.toBlog(contentEntity.content))
                } else {
                    Result.Error(msg = "Failed to fetch blog content: ${contentResult.msg}")
                }
            }
        }
    }
}