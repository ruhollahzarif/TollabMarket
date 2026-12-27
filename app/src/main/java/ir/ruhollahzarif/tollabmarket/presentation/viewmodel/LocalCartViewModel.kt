package ir.ruhollahzarif.tollabmarket.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import ir.ruhollahzarif.tollabmarket.domain.model.LocalCart
import ir.ruhollahzarif.tollabmarket.domain.repository.LocalCartRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LocalCartViewModel @Inject constructor(
    private val repository: LocalCartRepository
) : ViewModel() {

    var carts = repository.getCarts()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun addCart(cart: LocalCart) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.addCart(cart)
        }
    }

    fun deleteCart(cart: LocalCart) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteCart(cart)
        }
    }


    fun increaseCartQuantity(cart: LocalCart) {
        viewModelScope.launch(Dispatchers.IO) {
            val newCart = cart.copy(quantity = cart.quantity + 1)
            repository.updateCart(newCart)
        }
    }

    fun decreaseCartQuantity(cart: LocalCart) {
        viewModelScope.launch(Dispatchers.IO) {
            val quantity = cart.quantity
            if (quantity < 2) return@launch
            val newCart = cart.copy(quantity = quantity - 1)
            repository.updateCart(newCart)
        }
    }

}