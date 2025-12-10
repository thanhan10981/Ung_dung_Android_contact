package com.example.myapplication.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.example.myapplication.data.local.database.dao.ContactDao
import com.example.myapplication.domain.repository.ContactRepository
import com.example.myapplication.data.repository.ContactRepositoryImpl
import com.example.myapplication.data.repository.DeviceContactDataSourceImpl
import com.example.myapplication.domain.repository.DeviceContactDataSource
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideContactRepository(
        contactDao: ContactDao
    ): ContactRepository = ContactRepositoryImpl(contactDao)

    @Provides
    @Singleton
    fun provideDeviceContactDataSource(
        @ApplicationContext context: Context,
        contactDao: ContactDao
    ): DeviceContactDataSource = DeviceContactDataSourceImpl(context, contactDao)
}