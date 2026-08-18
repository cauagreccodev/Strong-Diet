package com.strongdiet.android.ui.diet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.strongdiet.android.data.remote.RetrofitClient
import com.strongdiet.android.data.remote.dto.DietDayDto
import com.strongdiet.android.data.repository.DietRepositoryImpl
import com.strongdiet.android.domain.repository.DietRepository
import com.strongdiet.android.util.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * ViewModel para a tela de dieta.
 * Utiliza StateFlow com UiState para Unidirectional Data Flow.
 */
class DietViewModel : ViewModel() {

    private val repository: DietRepository = DietRepositoryImpl(RetrofitClient.apiService)

    private val _dietDayState = MutableStateFlow<UiState<DietDayDto>>(UiState.Idle)
    val dietDayState: StateFlow<UiState<DietDayDto>> = _dietDayState.asStateFlow()

    private val _selectedDate = MutableStateFlow(LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE))
    val selectedDate: StateFlow<String> = _selectedDate.asStateFlow()

    // TODO: Substituir por userId real após implementar autenticação
    private val userId = "demo-user"

    fun loadDietDay(date: String = _selectedDate.value) {
        viewModelScope.launch {
            _dietDayState.value = UiState.Loading
            try {
                val response = repository.getDietDay(userId, date)
                _dietDayState.value = UiState.Success(response)
            } catch (e: Exception) {
                _dietDayState.value = UiState.Error(e.message ?: "Erro ao carregar dieta do dia")
            }
        }
    }

    fun addMealByBarcode(barcode: String) {
        viewModelScope.launch {
            _dietDayState.value = UiState.Loading
            try {
                repository.addMealByBarcode(userId, barcode, _selectedDate.value)
                loadDietDay() // Recarrega o dia após adicionar
            } catch (e: Exception) {
                _dietDayState.value = UiState.Error(e.message ?: "Erro ao escanear produto")
            }
        }
    }

    fun setDate(date: String) {
        _selectedDate.value = date
        loadDietDay(date)
    }
}
