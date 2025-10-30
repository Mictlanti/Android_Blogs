package com.horizon.androidblogs.di

import com.horizon.androidblogs.data.local.BlogDatabase
import com.horizon.androidblogs.data.local.DatabaseFactory
import com.horizon.androidblogs.data.remote.HttpClientFactory
import com.horizon.androidblogs.data.remote.KtorRemoteBlogDataSource
import com.horizon.androidblogs.data.remote.RemoteBlogDataSource
import com.horizon.androidblogs.data.repository.BlogRepoImpl
import com.horizon.androidblogs.domain.repository.BlogRepository
import com.horizon.androidblogs.ui.viewmodel.BlogContentViewModel
import com.horizon.androidblogs.ui.viewmodel.BlogListViewModel
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val koinMainModule = module {

    single { DatabaseFactory.create(get()) }
    single { get<BlogDatabase>().blogDao() }

    single { HttpClientFactory.create(OkHttp.create()) }

    singleOf(::KtorRemoteBlogDataSource).bind<RemoteBlogDataSource>()
    singleOf(::BlogRepoImpl).bind<BlogRepository>()

    viewModelOf(::BlogListViewModel)
    viewModelOf(::BlogContentViewModel)
}