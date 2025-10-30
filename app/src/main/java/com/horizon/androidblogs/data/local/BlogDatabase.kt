package com.horizon.androidblogs.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.horizon.androidblogs.data.local.entity.BlogContentEntity
import com.horizon.androidblogs.data.local.entity.BlogEntity

@Database(entities = [BlogEntity::class, BlogContentEntity::class], version = 2, exportSchema = false)
abstract class BlogDatabase : RoomDatabase() {

    abstract fun blogDao() : BlogDao

}