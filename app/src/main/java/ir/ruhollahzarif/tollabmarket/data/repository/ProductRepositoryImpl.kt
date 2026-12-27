package ir.ruhollahzarif.tollabmarket.data.repository

import android.R.attr.name
import ir.ruhollahzarif.tollabmarket.data.remote.api.ProductApi
import ir.ruhollahzarif.tollabmarket.domain.model.Product
import ir.ruhollahzarif.tollabmarket.domain.repository.ProductRepository
import ir.ruhollahzarif.tollabmarket.domain.result.PageData
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: ProductApi
) : BaseRepository(), ProductRepository {

    override suspend fun getProductById(id: Long): RepositoryResult<Product> =
        safeApiCall { api.getProductById(id) }

    override suspend fun getProductsByCategoryId(
        id: Long,
        pageNumber: Int,
        pageSize: Int
    ): RepositoryResult<PageData<Product>> = safeApiCall {
        api.getProductsByCategoryId(id, pageNumber, pageSize)
    }

    override suspend fun searchProductByName(
        name: String,
        pageNumber: Int,
        pageSize: Int
    ): RepositoryResult<PageData<Product>> = safeApiCall {
        api.searchProductByName(name, pageNumber, pageSize)
    }
}

