package com.uandcode.playground.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.elveum.container.containerMap
import com.elveum.container.pendingContainer
import com.elveum.container.successContainer
import com.uandcode.playground.domain.GetItemsUseCase
import com.uandcode.playground.domain.entities.Item
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ItemsViewModel @Inject constructor(
    private val getItemsUseCase: GetItemsUseCase
) : ViewModel() {

    val uiState = flow { emit(getItemsUseCase()) }
        .map { successContainer(State(it)) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(
                stopTimeoutMillis = 1000,
                replayExpirationMillis = 0,
            ),
            initialValue = pendingContainer(),
        )

    data class State(
        val items: List<Item>,
    )

}
