package com.horizon.androidblogs.data.mapper

import com.horizon.androidblogs.data.local.entity.BlogEntity
import com.horizon.androidblogs.data.remote.dto.BlogDto
import com.horizon.androidblogs.domain.model.Blog

fun BlogDto.toBlog() = Blog(
    id = id,
    title = title,
    thumbnailUrl = thumbnailUrl,
    contentUrl = contentUrl,
    content = null
)

fun List<BlogDto>.toBlogList() = map {
    it.toBlog()
}

fun BlogDto.toBlogEntity() = BlogEntity(
    id = id,
    title = title,
    thumbnailUrl = thumbnailUrl,
    contentUrl = contentUrl
)

fun List<BlogDto>.toBlogEntityList() = map {
    it.toBlogEntity()
}