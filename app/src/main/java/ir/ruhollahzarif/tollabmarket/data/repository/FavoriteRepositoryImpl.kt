package ir.ruhollahzarif.tollabmarket.data.repository

import ir.ruhollahzarif.tollabmarket.data.remote.api.FavoriteApi
import ir.ruhollahzarif.tollabmarket.domain.model.Favorite
import ir.ruhollahzarif.tollabmarket.domain.model.Product
import ir.ruhollahzarif.tollabmarket.domain.repository.FavoriteRepository
import ir.ruhollahzarif.tollabmarket.domain.result.PageData
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult
import javax.inject.Inject

class FavoriteRepositoryImpl @Inject constructor(
    private val api: FavoriteApi
) : BaseRepository(), FavoriteRepository {

    override suspend fun getAllFavoriteProductsByUserId(
        userId: Long,
        pageNumber: Int,
        pageSize: Int
    ): RepositoryResult<PageData<Product>> = safeApiCall {
        api.getAllFavoriteProductsByUserId(userId, pageNumber, pageSize)
    }

    override suspend fun insertFavorite(favorite: Favorite): RepositoryResult<Unit> =
        safeApiCall { api.insertFavorite(favorite) }

    override suspend fun deleteFavorite(favorite: Favorite): RepositoryResult<Unit> =
        safeApiCall { api.deleteFavorite(favorite) }
}

