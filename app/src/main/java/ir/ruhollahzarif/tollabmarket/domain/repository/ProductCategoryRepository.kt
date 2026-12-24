package ir.ruhollahzarif.tollabmarket.domain.repository

import ir.ruhollahzarif.tollabmarket.domain.model.ProductCategory
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult

interface ProductCategoryRepository {
    suspend fun getAllProductCategories(): RepositoryResult<List<ProductCategory>>
    suspend fun getProductCategoryById(id: Long): RepositoryResult<ProductCategory>
}
