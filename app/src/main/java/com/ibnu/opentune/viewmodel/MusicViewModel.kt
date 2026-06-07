package com.ibnu.opentune.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ibnu.opentune.data.model.Track
import com.ibnu.opentune.data.remote.MusicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MusicUiState(
    val query: String = "lofi",
    val tracks: List<Track> = emptyList(),
    val selectedTrack: Track? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val missingApiKey: Boolean = false
)

class MusicViewModel(
    private val repository: MusicRepository = MusicRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(MusicUiState())
    val uiState: StateFlow<MusicUiState> = _uiState.asStateFlow()

    init {
        search()
    }

    fun onQueryChange(value: String) {
        _uiState.update { it.copy(query = value) }
    }

    fun selectTrack(track: Track) {
        _uiState.update { it.copy(selectedTrack = track) }
    }

    fun search() {
        val query = uiState.value.query.trim()
        if (query.isBlank()) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, errorMessage = null, missingApiKey = false)
            }

            repository.searchTracks(query)
                .onSuccess { tracks ->
                    _uiState.update {
                        it.copy(
                            tracks = tracks,
                            selectedTrack = tracks.firstOrNull(),
                            isLoading = false,
                            missingApiKey = tracks.isEmpty()
                        )
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Unable to load music."
                        )
                    }
                }
        }
    }
}
