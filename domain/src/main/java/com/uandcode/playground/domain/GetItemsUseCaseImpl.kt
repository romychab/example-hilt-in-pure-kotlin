package com.uandcode.playground.domain

import com.uandcode.playground.domain.entities.Item
import com.uandcode.playground.domain.repositories.ItemsRepository
import javax.inject.Inject

internal class GetItemsUseCaseImpl @Inject constructor(
    private val itemsRepository: ItemsRepository
) : GetItemsUseCase {
    
    override suspend fun invoke(): List<Item> {
        return itemsRepository.getItems()
    }

}
