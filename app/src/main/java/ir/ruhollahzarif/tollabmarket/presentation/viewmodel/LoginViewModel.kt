package ir.ruhollahzarif.tollabmarket.presentation.viewmodel

import dagger.hilt.android.lifecycle.HiltViewModel
import ir.ruhollahzarif.tollabmarket.domain.model.LocalUser
import ir.ruhollahzarif.tollabmarket.domain.repository.LocalUserRepository
import ir.ruhollahzarif.tollabmarket.domain.repository.UserRepository
import ir.ruhollahzarif.tollabmarket.presentation.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import kotlin.text.isBlank

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val localUserRepository: LocalUserRepository
) : BaseViewModel() {

    private val _formState = MutableStateFlow(LoginFormState())
    val formState = _formState.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun login(
        phoneNumber: String,
        password: String,
        onError: (String?) -> Unit,
        onSuccess: (LocalUser) -> Unit
    ) {
        if (!validateForm() || isLoading.value) return

        loadData(
            stateSetter = {
                if (it is UiState.Loading) {
                    _isLoading.value = true
                }
            },
            finalSetter = { state ->
                when (state) {

                    is UiState.Success -> {
                        _isLoading.value = false
                        val localUser = state.data.toLocalUser()
                        localUserRepository.saveUser(localUser)
                        onSuccess(localUser)
                    }

                    is UiState.Error -> {
                        _isLoading.value = false
                        onError(state.message)
                    }

                    else -> Unit
                }
            },
            loader = {
                userRepository.login(phoneNumber, password)
            }
        )
    }

    fun onFieldChange(field: LoginField, value: String) {
        _formState.update { fields ->
            when (field) {
                LoginField.PHONE_NUMBER ->
                    fields.copy(phoneNumber = value, phoneNumberError = false)

                LoginField.PASSWORD ->
                    fields.copy(password = value, passwordError = false)
            }
        }
    }

    private fun validateForm(): Boolean {
        val form = _formState.value
        val updated = form.copy(
            phoneNumberError = form.phoneNumber.isBlank(),
            passwordError = form.password.isBlank(),
        )

        _formState.value = updated

        return !(updated.phoneNumberError ||
                updated.passwordError)
    }

}

data class LoginFormState(
    val phoneNumber: String = "",
    val password: String = "",
    val phoneNumberError: Boolean = false,
    val passwordError: Boolean = false
)

enum class LoginField {
    PHONE_NUMBER,
    PASSWORD
}

