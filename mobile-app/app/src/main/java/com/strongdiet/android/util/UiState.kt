package com.strongdiet.android.util

/**
 * Sealed class para representar estados de UI de forma unidirecional (UDF).
 * Utilizada nos ViewModels com StateFlow para gerenciar Idle, Loading, Success e Error.
 */
sealed class UiState<out T> {

    /** Estado inicial — nenhuma ação foi disparada. */
    data object Idle : UiState<Nothing>()

    /** Carregando dados — exibir shimmer/loading. */
    data object Loading : UiState<Nothing>()

    /** Dados carregados com sucesso. */
    data class Success<T>(val data: T) : UiState<T>()

    /** Erro com mensagem descritiva. */
    data class Error(val message: String) : UiState<Nothing>()
}
