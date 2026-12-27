package ir.ruhollahzarif.tollabmarket.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import dagger.hilt.android.lifecycle.HiltViewModel
import ir.ruhollahzarif.tollabmarket.domain.model.Product
import ir.ruhollahzarif.tollabmarket.domain.repository.ProductRepository
import ir.ruhollahzarif.tollabmarket.presentation.state.UiState
import javax.inject.Inject
import kotlin.collections.firstOrNull

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : BaseViewModel() {

    var product by mutableStateOf(Product())
        private set

    fun loadProduct(id: Long) {
        loadData(stateSetter = {
            if (it is UiState.Success) {
                product = it.data
            }
        }) {
            productRepository.getProductById(id)
        }
    }

}
