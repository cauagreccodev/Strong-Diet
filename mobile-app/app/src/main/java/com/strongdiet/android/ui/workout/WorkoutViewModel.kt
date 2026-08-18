package com.strongdiet.android.ui.workout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.strongdiet.android.data.remote.RetrofitClient
import com.strongdiet.android.data.remote.dto.WorkoutSessionDto
import com.strongdiet.android.data.repository.WorkoutRepositoryImpl
import com.strongdiet.android.domain.repository.WorkoutRepository
import com.strongdiet.android.util.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel para a tela de treino.
 * Utiliza StateFlow com UiState para Unidirectional Data Flow.
 */
class WorkoutViewModel : ViewModel() {

    private val repository: WorkoutRepository = WorkoutRepositoryImpl(RetrofitClient.apiService)

    private val _historyState = MutableStateFlow<UiState<List<WorkoutSessionDto>>>(UiState.Idle)
    val historyState: StateFlow<UiState<List<WorkoutSessionDto>>> = _historyState.asStateFlow()

    // TODO: Substituir por userId real após implementar autenticação
    private val userId = "demo-user"

    fun loadHistory() {
        viewModelScope.launch {
            _historyState.value = UiState.Loading
            try {
                val history = repository.getWorkoutHistory(userId)
                _historyState.value = UiState.Success(history)
            } catch (e: Exception) {
                _historyState.value = UiState.Error(e.message ?: "Erro ao carregar histórico")
            }
        }
    }
}
