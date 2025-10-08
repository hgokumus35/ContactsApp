package com.hgokumus.contactsapp.di

import android.content.Context
import android.content.res.Configuration
import androidx.room.Room
import com.hgokumus.contactsapp.data.local.AppDatabase
import com.hgokumus.contactsapp.data.local.dao.SearchDao
import com.hgokumus.contactsapp.utils.ResourceProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideResourceProvider(
        @ApplicationContext context: Context
    ) : ResourceProvider {
        val config: Configuration = context.resources.configuration
        return ResourceProvider(context.createConfigurationContext(config))
    }

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ) : AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "appdb.db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun provideSearchDao(
        appDatabase: AppDatabase
    ) : SearchDao {
        return appDatabase.searchDao()
    }
}