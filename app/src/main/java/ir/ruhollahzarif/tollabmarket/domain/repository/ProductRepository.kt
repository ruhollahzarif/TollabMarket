package ir.ruhollahzarif.tollabmarket.domain.repository

import ir.ruhollahzarif.tollabmarket.domain.model.Product
import ir.ruhollahzarif.tollabmarket.domain.result.PageData
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult

interface ProductRepository {
    suspend fun getProductById(id: Long): RepositoryResult<Product>

    suspend fun getProductsByCategoryId(
        id: Long,
        pageNumber: Int,
        pageSize: Int
    ): RepositoryResult<PageData<Product>>

    suspend fun searchProductByName(
        name: String,
        pageNumber: Int,
        pageSize: Int
    ): RepositoryResult<PageData<Product>>
}
