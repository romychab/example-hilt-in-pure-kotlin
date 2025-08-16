package com.uandcode.playground.domain.repositories

import com.uandcode.playground.domain.entities.Item

interface ItemsRepository {
    suspend fun getItems(): List<Item>
}
