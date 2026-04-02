package com.example.swapi.di.modules

import com.example.swapi.data.retrofit.services.FilmService
import com.example.swapi.data.retrofit.services.PeopleService
import com.example.swapi.data.retrofit.services.PlanetService
import com.example.swapi.data.retrofit.services.SpeciesService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {
    private const val BASE_URL = "https://swapi.dev/api/"
    private const val CONNECTION_TIMEOUT = 10L
    private const val READ_TIMEOUT = 20L

    @Provides
    @Singleton
    fun provideHttpLoggingInterceptor() = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
        //level = HttpLoggingInterceptor.Level.NONE
    }

    @Provides
    @Singleton
    fun provideHttpClient(interceptor: HttpLoggingInterceptor) =
        OkHttpClient.Builder()
            .connectTimeout(CONNECTION_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(READ_TIMEOUT * 2, TimeUnit.SECONDS)
            .addInterceptor(interceptor)
            .build()

    @Provides
    @Singleton
    fun provideRetrofit(httpClient: OkHttpClient) =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideFilmService(retrofit: Retrofit) = retrofit.create(FilmService::class.java)

    @Provides
    @Singleton
    fun providePeopleService(retrofit: Retrofit) = retrofit.create(PeopleService::class.java)

    @Provides
    @Singleton
    fun providePlanetService(retrofit: Retrofit) = retrofit.create(PlanetService::class.java)

    @Provides
    @Singleton
    fun provideSpeciesService(retrofit: Retrofit) = retrofit.create(SpeciesService::class.java)
}