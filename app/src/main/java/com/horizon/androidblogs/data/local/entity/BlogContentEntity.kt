package com.horizon.androidblogs.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.horizon.androidblogs.data.util.Constants

@Entity(tableName = Constants.BLOG_CONTENT_TABLE)
data class BlogContentEntity(
    @PrimaryKey val blogId: Int,
    val content: String
)
