package ir.ruhollahzarif.tollabmarket.presentation.state

sealed class UiState<out T>(
    open val data: T? = null
) {

    data class Loading<T>(
        override val data: T? = null
    ) : UiState<T>(data)

    data class Success<T>(
        override val data: T
    ) : UiState<T>(data)

    data class Error<T>(
        val message: String?,
        override val data: T? = null
    ) : UiState<T>(data)
}
