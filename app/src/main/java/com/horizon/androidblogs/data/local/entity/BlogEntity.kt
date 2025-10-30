package com.horizon.androidblogs.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.horizon.androidblogs.data.util.Constants

@Entity(tableName = Constants.BLOG_TABLE)
data class BlogEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val thumbnailUrl: String,
    val contentUrl: String
)