package com.horizon.androidblogs.data.remote

import com.horizon.androidblogs.data.remote.dto.BlogDto
import com.horizon.androidblogs.data.util.Constants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import com.horizon.androidblogs.domain.util.Result
import io.ktor.client.statement.bodyAsText
import java.net.UnknownHostException

class KtorRemoteBlogDataSource(
    private val httpClient: HttpClient
) : RemoteBlogDataSource{

    override suspend fun getAllBlogs(): Result<List<BlogDto>> {
        return try {
            val responses =  httpClient.get(urlString = Constants.GITHUB_URL)
            val blogs = responses.body<List<BlogDto>>()
            Result.Success(blogs)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.Error(msg = "Something went wrong. ${e.message}")
        } catch (e: UnknownHostException) {
            Result.Error(msg = "Network error. Please verify your internet connection {${e.message}")
        }
    }

    override suspend fun fetchBlogContent(url: String): Result<String> {
        return try {
            val responses =  httpClient.get(urlString = url)
            val blogContent = responses.bodyAsText()
            Result.Success(blogContent)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.Error(msg = "Something went wrong. ${e.message}")
        } catch (e: UnknownHostException) {
            Result.Error(msg = "Network error. Please verify your internet connection {${e.message}")
        }
    }
}