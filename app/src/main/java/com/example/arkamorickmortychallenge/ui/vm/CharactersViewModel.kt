package com.example.arkamorickmortychallenge.ui.vm

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.arkamorickmortychallenge.data.model.CharacterDto
import com.example.arkamorickmortychallenge.data.repository.CharactersRepository
import com.example.arkamorickmortychallenge.ui.state.UiState
import com.example.arkamorickmortychallenge.ui.util.mapErrorMessage
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CharactersViewModel(
    private val repo: CharactersRepository,
    private val appContext: Context
) : ViewModel() {

    private val _events = MutableSharedFlow<String>()
    val events: SharedFlow<String> = _events

    private val _state = MutableStateFlow<UiState<List<CharacterDto>>>(UiState.Loading)
    val state: StateFlow<UiState<List<CharacterDto>>> = _state

    private var cached: List<CharacterDto> = emptyList()

    init {
        load()
    }

    fun load() {
        val hasCache = cached.isNotEmpty()
        if (!hasCache) {
            _state.value = UiState.Loading
        } else {
            _state.value = UiState.Success(cached, isRefreshing = true)
        }

        viewModelScope.launch {
            runCatching { repo.fetchCharacters() }
                .onSuccess { list ->
                    cached = list
                    _state.value = UiState.Success(list, isRefreshing = false)
                }
                .onFailure { e ->
                    val msg = mapErrorMessage(e)
                    if (cached.isNotEmpty()) {
                        _state.value = UiState.Success(cached, isRefreshing = false)
                        _events.emit(msg)
                    } else {
                        _state.value = UiState.Error(mapErrorMessage(e))
                    }
                }
        }
    }
}
