package com.uandcode.playground.domain.di

import com.uandcode.playground.domain.GetItemsUseCase
import com.uandcode.playground.domain.GetItemsUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal interface DomainModule {

    @Binds
    fun bindGetItemsUseCase(
        impl: GetItemsUseCaseImpl
    ): GetItemsUseCase

}
