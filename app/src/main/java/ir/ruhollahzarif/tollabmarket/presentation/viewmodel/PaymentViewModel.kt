package ir.ruhollahzarif.tollabmarket.presentation.viewmodel

import dagger.hilt.android.lifecycle.HiltViewModel
import ir.ruhollahzarif.tollabmarket.domain.model.LocalCart
import ir.ruhollahzarif.tollabmarket.domain.model.LocalUser
import ir.ruhollahzarif.tollabmarket.domain.model.Order
import ir.ruhollahzarif.tollabmarket.domain.model.OrderItem
import ir.ruhollahzarif.tollabmarket.domain.model.Product
import ir.ruhollahzarif.tollabmarket.domain.model.Profile
import ir.ruhollahzarif.tollabmarket.domain.model.User
import ir.ruhollahzarif.tollabmarket.domain.repository.LocalCartRepository
import ir.ruhollahzarif.tollabmarket.domain.repository.OrderRepository
import ir.ruhollahzarif.tollabmarket.domain.usecase.LoginUseCase
import ir.ruhollahzarif.tollabmarket.presentation.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import kotlin.collections.map
import kotlin.text.isBlank

@HiltViewModel
class PaymentViewModel @Inject constructor(
    private val orderRepository: OrderRepository,
    private val cartRepository: LocalCartRepository,
    private val loginUseCase: LoginUseCase
) : BaseViewModel() {

    private val _formState = MutableStateFlow(PaymentFormState())
    val formState = _formState.asStateFlow()

    private val _paymentState = MutableStateFlow<UiState<String>?>(null)
    val paymentState = _paymentState.asStateFlow()

    fun goToPayment(
        currentUser: LocalUser?,
        carts: List<LocalCart>
    ) {
        if (!validateForm(currentUser) || paymentState.value is UiState.Loading) return

        val order = buildOrder(currentUser, carts)

        submitPayment(order, currentUser)
    }

    private fun validateForm(currentUser: LocalUser?): Boolean {
        val form = _formState.value
        val updated = form.copy(
            fullNameError = form.fullName.isBlank(),
            phoneNumberError = form.phoneNumber.isBlank(),
            passwordError = currentUser == null && form.password.isBlank(),
            addressError = form.address.isBlank(),
            streetNumberError = form.streetNumber.isBlank(),
            unitNumberError = form.unitNumber.isBlank()
        )

        _formState.value = updated

        return !(updated.fullNameError ||
                updated.phoneNumberError ||
                updated.passwordError ||
                updated.addressError ||
                updated.streetNumberError ||
                updated.unitNumberError)
    }

    private fun buildOrder(
        currentUser: LocalUser?,
        carts: List<LocalCart>
    ): Order {
        val form = _formState.value

        return Order(

            user = User(
                id = currentUser?.userId ?: 0,
                phoneNumber = form.phoneNumber,
                password = form.password,
                profile = Profile(
                    id = currentUser?.profileId ?: 0,
                    fullName = form.fullName,
                    address = form.address,
                    streetNumber = form.streetNumber,
                    unitNumber = form.unitNumber
                )
            ),

            orderItems = carts.map { cart ->
                OrderItem(
                    quantity = cart.quantity,
                    product = Product(
                        id = cart.productId
                    )
                )
            }

        )
    }

    private fun submitPayment(
        order: Order,
        currentUser: LocalUser?
    ) {
        loadData(
            stateSetter = { _paymentState.value = it },
            finalSetter = {
                if (it is UiState.Success && it.data.isNotEmpty()) {
                    login(currentUser, order.user)
                    cartRepository.deleteAll()
                }
                _paymentState.value = it
            }
        ) {
            orderRepository.goToPayment(order)
        }
    }

    private suspend fun login(
        currentUser: LocalUser?,
        user: User
    ) {
        if (currentUser == null) {
            loginUseCase(
                phoneNumber = user.phoneNumber,
                password = user.password
            )
        }
    }

    fun loadUser(user: LocalUser?) {
        user ?: return
        _formState.update {
            it.copy(
                fullName = user.fullName,
                phoneNumber = user.phoneNumber,
                address = user.address,
                streetNumber = user.streetNumber,
                unitNumber = user.unitNumber
            )
        }
    }

    fun onFieldChange(field: PaymentField, value: String) {
        _formState.update { fields ->
            when (field) {
                PaymentField.FULL_NAME ->
                    fields.copy(fullName = value, fullNameError = false)

                PaymentField.PHONE_NUMBER ->
                    fields.copy(phoneNumber = value, phoneNumberError = false)

                PaymentField.PASSWORD ->
                    fields.copy(password = value, passwordError = false)

                PaymentField.ADDRESS ->
                    fields.copy(address = value, addressError = false)

                PaymentField.STREET_NUMBER ->
                    fields.copy(streetNumber = value, streetNumberError = false)

                PaymentField.UNIT_NUMBER ->
                    fields.copy(unitNumber = value, unitNumberError = false)
            }
        }
    }

    fun resetUiState() {
        _paymentState.value = null
    }
}

data class PaymentFormState(
    val fullName: String = "",
    val phoneNumber: String = "",
    val password: String = "",
    val address: String = "",
    val streetNumber: String = "",
    val unitNumber: String = "",
    val fullNameError: Boolean = false,
    val phoneNumberError: Boolean = false,
    val passwordError: Boolean = false,
    val addressError: Boolean = false,
    val streetNumberError: Boolean = false,
    val unitNumberError: Boolean = false,
)

enum class PaymentField {
    FULL_NAME,
    PHONE_NUMBER,
    PASSWORD,
    ADDRESS,
    STREET_NUMBER,
    UNIT_NUMBER
}
