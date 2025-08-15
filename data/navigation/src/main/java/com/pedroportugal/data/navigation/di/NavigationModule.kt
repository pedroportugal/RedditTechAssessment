package com.pedroportugal.data.navigation.di

import com.pedroportugal.data.navigation.AppNavigatorImpl
import com.pedroportugal.core.navigation.abstractions.NavEventProvider
import com.pedroportugal.core.navigation.abstractions.AppNavigator
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class NavigationModule {

    @Singleton
    @Binds
    abstract fun bindNavigationEventProvider(impl: AppNavigatorImpl): NavEventProvider

    @Singleton
    @Binds
    abstract fun bindAppNavigator(impl: AppNavigatorImpl): AppNavigator
}
