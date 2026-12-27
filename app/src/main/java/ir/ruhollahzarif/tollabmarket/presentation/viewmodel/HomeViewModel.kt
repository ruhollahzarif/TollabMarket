package ir.ruhollahzarif.tollabmarket.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import dagger.hilt.android.lifecycle.HiltViewModel
import ir.ruhollahzarif.tollabmarket.data.remote.dto.ApiResponse
import ir.ruhollahzarif.tollabmarket.domain.model.Product
import ir.ruhollahzarif.tollabmarket.domain.model.ProductCategory
import ir.ruhollahzarif.tollabmarket.domain.model.Slider
import ir.ruhollahzarif.tollabmarket.domain.repository.ProductCategoryRepository
import ir.ruhollahzarif.tollabmarket.domain.repository.ProductRepository
import ir.ruhollahzarif.tollabmarket.domain.repository.SliderRepository
import ir.ruhollahzarif.tollabmarket.presentation.state.UiState
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val sliderRepository: SliderRepository,
    private val productCategoryRepository: ProductCategoryRepository,
    private val productRepository: ProductRepository
) : BaseViewModel() {

    var sliders by mutableStateOf<UiState<List<Slider>>>(UiState.Loading())
        private set

    var categories by mutableStateOf<UiState<List<ProductCategory>>>(UiState.Loading())
        private set

    var products by mutableStateOf<UiState<Product>>(UiState.Loading())
        private set

    init {
        loadSliders()
        loadCategories()
    }

    fun loadSliders() {
        loadData(stateSetter = { sliders = it }) {
            sliderRepository.getAllSliders()
        }
    }

    fun loadCategories() {
        loadData(stateSetter = { categories = it }) {
            productCategoryRepository.getAllProductCategories()
        }
    }

}
