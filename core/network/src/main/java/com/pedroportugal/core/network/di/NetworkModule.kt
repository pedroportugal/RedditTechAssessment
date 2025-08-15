package com.pedroportugal.core.network.di

import android.content.Context
import com.pedroportugal.core.network.qualifiers.DemoOkHttpClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface NetworkModule {

    companion object {
        private const val OKHTTP_TIMEOUT = 20L

        @Singleton
        @Provides
        @DemoOkHttpClient
        fun providesDemoOkHttpClient(
            @ApplicationContext context: Context,
        ): OkHttpClient {
            return OkHttpClient.Builder()
                .connectTimeout(OKHTTP_TIMEOUT, TimeUnit.SECONDS)
                .readTimeout(OKHTTP_TIMEOUT, TimeUnit.SECONDS)
                .writeTimeout(OKHTTP_TIMEOUT, TimeUnit.SECONDS)
                .build()
        }
    }
}

