package ir.ruhollahzarif.tollabmarket.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import ir.ruhollahzarif.tollabmarket.domain.repository.LocalUserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LocalUserViewModel @Inject constructor(
    private val userLocalRepository: LocalUserRepository
) : ViewModel() {

    val currentUser = userLocalRepository.getCurrentUser()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            null
        )

    fun logout() {
        viewModelScope.launch(Dispatchers.IO) {
            userLocalRepository.deleteAll()
        }
    }

}