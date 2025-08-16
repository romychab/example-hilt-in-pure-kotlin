package com.uandcode.playground.domain

import com.uandcode.playground.domain.entities.Item

interface GetItemsUseCase {
    suspend operator fun invoke(): List<Item>
}
