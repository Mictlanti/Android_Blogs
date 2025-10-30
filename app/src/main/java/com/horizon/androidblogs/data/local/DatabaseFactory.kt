package com.horizon.androidblogs.data.local

import android.content.Context
import androidx.room.Room
import com.horizon.androidblogs.data.util.Constants

object DatabaseFactory {

    fun create(context: Context) : BlogDatabase {
        return Room
            .databaseBuilder(
                context = context.applicationContext,
                klass = BlogDatabase::class.java,
                name = Constants.BLOG_DATABASE_NAME
            )
            .fallbackToDestructiveMigration()
            .build()
    }

}