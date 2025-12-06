package com.example.cinescout.di

import com.example.cinescout.data.api.TmdbApi
import com.example.cinescout.data.repository.MovieRepositoryImpl
import com.example.cinescout.domain.repository.MovieRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideMovieRepository(api: TmdbApi): MovieRepository =
        MovieRepositoryImpl(api)
}