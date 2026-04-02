package com.example.swapi.di.modules

import android.content.Context
import com.example.swapi.data.CharacterRepositoryImpl
import com.example.swapi.data.retrofit.RemoteDataSource
import com.example.swapi.data.storage.AppDb
import com.example.swapi.domain.CharacterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {
    @Provides
    @Singleton
    fun provideDataBase(@ApplicationContext context: Context) = AppDb.getDataBase(context)

    @Provides
    @Singleton
    fun provideCharacterRepository(
            appDb: AppDb,
            remoteDataSource: RemoteDataSource
    ): CharacterRepository = CharacterRepositoryImpl(
        localDataSource = appDb,
        remoteDataSource = remoteDataSource
    )
}