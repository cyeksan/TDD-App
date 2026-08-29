package com.example.tddapp.di

import com.example.tddapp.data.PlaylistApi
import com.example.tddapp.data.mapper.PlaylistMapper
import com.example.tddapp.data.repository.PlaylistRepositoryImpl
import com.example.tddapp.data.service.PlaylistDataSourceImpl
import com.example.tddapp.domain.repository.PlaylistRepository
import com.example.tddapp.domain.service.PlaylistDataSource
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            // Android emulator alias for the host machine; this sample expects a local API on port 2999.
            .baseUrl("http://10.0.2.2:2999/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun providePlaylistApi(retrofit: Retrofit): PlaylistApi {
        return retrofit.create(PlaylistApi::class.java)
    }

    @Provides
    @Singleton
    fun providePlaylistMapper(): PlaylistMapper {
        return PlaylistMapper()
    }
}

@Module
@InstallIn(SingletonComponent::class)
abstract class PlaylistModule {
    @Binds
    abstract fun bindPlaylistDataSource(
        dataSource: PlaylistDataSourceImpl,
    ): PlaylistDataSource

    @Binds
    abstract fun bindPlaylistRepository(
        repository: PlaylistRepositoryImpl,
    ): PlaylistRepository
}
