package com.example.mviexample.di

import com.example.mviexample.data.FakeTodoApi
import com.example.mviexample.data.FakeTodoApiImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideFakeTodoApi(): FakeTodoApi = FakeTodoApiImpl()
}


