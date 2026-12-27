package ir.ruhollahzarif.tollabmarket.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import dagger.hilt.android.lifecycle.HiltViewModel
import ir.ruhollahzarif.tollabmarket.domain.model.Product
import ir.ruhollahzarif.tollabmarket.domain.repository.ProductRepository
import ir.ruhollahzarif.tollabmarket.presentation.state.UiState
import javax.inject.Inject
import kotlin.collections.orEmpty

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : BaseViewModel() {

    var products by mutableStateOf<UiState<List<Product>>>(UiState.Success(emptyList()))
        private set

    private var pageNumber = 0
    private val pageSize = 6
    private var isEndReached = false

    //Load more Pages
    fun loadProducts(categoryId: Long) {
        if (products is UiState.Loading || isEndReached) return

        loadData(stateSetter = {
            when (it) {
                is UiState.Loading -> products = UiState.Loading(products.data)
                is UiState.Success -> {
                    if (it.data.empty) {
                        isEndReached = true
                    }
                    pageNumber++
                    val current = products.data?.toMutableList() ?: mutableListOf()
                    current.addAll(it.data.content)
                    products = UiState.Success(current)
                }
                is UiState.Error -> products = UiState.Error(
                    message = it.message,
                    data = products.data.orEmpty()
                )
            }
        }) {
            productRepository.getProductsByCategoryId(categoryId, pageNumber, pageSize)
        }
    }

}
