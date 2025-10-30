package com.horizon.androidblogs.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Route {
    @Serializable
    data class BlogContentScreen(val blogId: Int) : Route
    @Serializable
    data object BlogListScreen : Route
}