package ir.ruhollahzarif.tollabmarket.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import dagger.hilt.android.lifecycle.HiltViewModel
import ir.ruhollahzarif.tollabmarket.domain.model.Order
import ir.ruhollahzarif.tollabmarket.domain.repository.OrderRepository
import ir.ruhollahzarif.tollabmarket.presentation.state.UiState
import javax.inject.Inject

@HiltViewModel
class OrderViewModel @Inject constructor(
    private val repository: OrderRepository
) : BaseViewModel() {

    var orders by mutableStateOf<UiState<List<Order>>>(UiState.Success(emptyList()))
        private set

    var order by mutableStateOf<UiState<Order>>(UiState.Loading())
        private set

    private var pageNumber = 0
    private val pageSize = 50
    private var isEndReached = false


    fun loadOrders(userId: Long, token: String) {
        if (orders is UiState.Loading || isEndReached) return

        loadData(stateSetter = {
            when (it) {
                is UiState.Loading -> orders = UiState.Loading(orders.data.orEmpty())
                is UiState.Success -> {
                    if (it.data.empty) {
                        isEndReached = true
                    }
                    pageNumber++
                    val current = orders.data?.toMutableList() ?: mutableListOf()
                    current.addAll(it.data.content)
                    orders = UiState.Success(current)
                }

                is UiState.Error -> orders = UiState.Error(
                    message = it.message,
                    data = orders.data.orEmpty()
                )
            }
        }) {
            repository.getAllUserOrders(
                userId = userId,
                pageNumber = pageNumber,
                pageSize = pageSize,
                token = token
            )
        }
    }

    fun loadOrder(id: Long, token: String) {
        loadData(stateSetter = { order = it }) {
            repository.getOrderById(
                id = id,
                token = token
            )
        }
    }

}
