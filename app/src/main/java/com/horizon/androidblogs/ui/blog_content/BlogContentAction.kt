package com.horizon.androidblogs.ui.blog_content

sealed interface BlogContentAction {

    data object Refresh : BlogContentAction

}