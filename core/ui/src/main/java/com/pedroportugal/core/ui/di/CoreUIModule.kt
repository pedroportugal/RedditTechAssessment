package com.pedroportugal.core.ui.di

import com.pedroportugal.core.ui.abstractions.TopAppBarHelper
import com.pedroportugal.core.ui.utils.TopAppBarHelperImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface CoreUIModule {

    @Singleton
    @Binds
    fun bindTopAppBarHelper(impl: TopAppBarHelperImpl): TopAppBarHelper
}