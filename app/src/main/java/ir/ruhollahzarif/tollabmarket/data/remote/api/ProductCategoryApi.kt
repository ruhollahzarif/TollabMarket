package ir.ruhollahzarif.tollabmarket.data.remote.api

import ir.ruhollahzarif.tollabmarket.data.remote.dto.ApiResponse
import ir.ruhollahzarif.tollabmarket.domain.model.ProductCategory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PUT
import retrofit2.http.POST
import retrofit2.http.Path

interface ProductCategoryApi {

    @GET("productCategory")
    suspend fun getAllProductCategories(): ApiResponse<List<ProductCategory>>

    @GET("productCategory/{id}")
    suspend fun getProductCategoryById(
        @Path("id") id: Long
    ): ApiResponse<ProductCategory>

    /*
    @POST("productCategory/insert")
    suspend fun insertProductCategory(
        @Body productCategory: ProductCategory,
        @Header("Authorization") token: String
    ): ApiResponse<ProductCategory>

    @PUT("productCategory/update")
    suspend fun updateProductCategory(
        @Body productCategory: ProductCategory,
        @Header("Authorization") token: String
    ): ApiResponse<ProductCategory>

    @PUT("productCategory/delete")
    suspend fun deleteProductCategory(
        @Body productCategory: ProductCategory,
        @Header("Authorization") token: String
    ): ApiResponse<Nothing>
    */
}
