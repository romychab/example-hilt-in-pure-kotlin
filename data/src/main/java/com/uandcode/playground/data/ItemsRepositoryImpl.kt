package com.uandcode.playground.data

import com.uandcode.playground.domain.entities.Item
import com.uandcode.playground.domain.repositories.ItemsRepository
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class ItemsRepositoryImpl @Inject constructor() : ItemsRepository {

    override suspend fun getItems(): List<Item> {
        delay(2000)

        return (1..100).map { index ->
            Item(
                id = index,
                title = "Item $index",
                description = "Description for item $index - ${generateRandomDescription()}"
            )
        }
    }

    private fun generateRandomDescription(): String {
        val adjectives = listOf("amazing", "wonderful", "fantastic", "incredible", "awesome", "brilliant")
        val nouns = listOf("feature", "component", "element", "aspect", "detail", "characteristic")
        return "${adjectives.random()} ${nouns.random()}"
    }

}
