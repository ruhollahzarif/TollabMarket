package ir.ruhollahzarif.tollabmarket.data.repository

import ir.ruhollahzarif.tollabmarket.data.remote.api.ProductCategoryApi
import ir.ruhollahzarif.tollabmarket.domain.model.ProductCategory
import ir.ruhollahzarif.tollabmarket.domain.repository.ProductCategoryRepository
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult
import javax.inject.Inject

class ProductCategoryRepositoryImpl @Inject constructor(
    private val api: ProductCategoryApi
) : BaseRepository(), ProductCategoryRepository {

    override suspend fun getAllProductCategories(): RepositoryResult<List<ProductCategory>> =
        safeApiCall { api.getAllProductCategories() }

    override suspend fun getProductCategoryById(id: Long): RepositoryResult<ProductCategory> =
        safeApiCall { api.getProductCategoryById(id) }
}

