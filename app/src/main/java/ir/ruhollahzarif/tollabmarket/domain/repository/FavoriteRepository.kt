package ir.ruhollahzarif.tollabmarket.domain.repository

import ir.ruhollahzarif.tollabmarket.domain.model.Favorite
import ir.ruhollahzarif.tollabmarket.domain.model.Product
import ir.ruhollahzarif.tollabmarket.domain.result.PageData
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult

interface FavoriteRepository {
    suspend fun getAllFavoriteProductsByUserId(
        userId: Long,
        pageNumber: Int,
        pageSize: Int
    ): RepositoryResult<PageData<Product>>

    suspend fun insertFavorite(favorite: Favorite): RepositoryResult<Unit>
    suspend fun deleteFavorite(favorite: Favorite): RepositoryResult<Unit>
}
