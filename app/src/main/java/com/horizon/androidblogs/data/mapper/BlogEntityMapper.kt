package com.horizon.androidblogs.data.mapper

import com.horizon.androidblogs.data.local.entity.BlogEntity
import com.horizon.androidblogs.domain.model.Blog

fun BlogEntity.toBlog(
    content: String? = null
) = Blog(
    id = id,
    title = title,
    thumbnailUrl = thumbnailUrl,
    contentUrl = contentUrl,
    content = content
)

fun List<BlogEntity>.toBlogList() = map { it.toBlog() }
