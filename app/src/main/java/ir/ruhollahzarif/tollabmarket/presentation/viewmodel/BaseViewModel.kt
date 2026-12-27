package ir.ruhollahzarif.tollabmarket.presentation.viewmodel

import android.R.attr.data
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult
import ir.ruhollahzarif.tollabmarket.presentation.state.UiState
import kotlinx.coroutines.launch

open class BaseViewModel : ViewModel() {
    protected fun <T> loadData(
        stateSetter: (UiState<T>) -> Unit,
        finalSetter: suspend (UiState<T>) -> Unit = { stateSetter(it) },
        loader: suspend () -> RepositoryResult<T>
    ) {
        stateSetter(UiState.Loading())
        viewModelScope.launch {
            try {
                val response = loader()
                if (response.status != 1) {
                    throw Exception(response.message)
                }
                val result = response.data
                    ?: throw Exception("داده‌ای دریافت نشد")
                finalSetter(UiState.Success(result))
            } catch (e: Exception) {
                finalSetter(UiState.Error(e.message))
            }
        }
    }
}
