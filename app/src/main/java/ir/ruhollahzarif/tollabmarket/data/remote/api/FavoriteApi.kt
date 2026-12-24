package ir.ruhollahzarif.tollabmarket.data.remote.api

import ir.ruhollahzarif.tollabmarket.data.remote.dto.ApiResponse
import ir.ruhollahzarif.tollabmarket.domain.model.Favorite
import ir.ruhollahzarif.tollabmarket.domain.model.Product
import ir.ruhollahzarif.tollabmarket.domain.result.PageData
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface FavoriteApi {

    @GET("favorite/user/{userId}")
    suspend fun getAllFavoriteProductsByUserId(
        @Path("userId") userId: Long,
        @Query("pageNumber") pageNumber: Int,
        @Query("pageSize") pageSize: Int
    ): ApiResponse<PageData<Product>>

    @POST("favorite/insert")
    suspend fun insertFavorite(
        @Body favorite: Favorite
    ): ApiResponse<Unit>

    @PUT("favorite/delete")
    suspend fun deleteFavorite(
        @Body favorite: Favorite
    ): ApiResponse<Unit>
}
