package ir.ruhollahzarif.tollabmarket.data.remote.api

import ir.ruhollahzarif.tollabmarket.data.remote.dto.ApiResponse
import ir.ruhollahzarif.tollabmarket.domain.model.Product
import ir.ruhollahzarif.tollabmarket.domain.result.PageData
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.PUT
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.GET
import retrofit2.http.Query

interface ProductApi {

    @GET("product/{id}")
    suspend fun getProductById(
        @Path("id") id: Long
    ): ApiResponse<Product>

    @GET("product/category/{id}")
    fun getProductsByCategoryId(
        @Path("id") id: Long,
        @Query("pageNumber") pageNumber: Int,
        @Query("pageSize") pageSize: Int
    ): ApiResponse<PageData<Product>>

    @GET("product/search/{string}")
    suspend fun searchProductByName(
        @Path("string") string: String,
        @Query("pageNumber") pageNumber: Int,
        @Query("pageSize") pageSize: Int
    ): ApiResponse<PageData<Product>>

    /*
    @POST("product/insert")
    suspend fun insertProduct(
        @Body product: Product,
        @Header("Authorization") token: String
    ): ApiResponse<Product>

    @POST("product/update")
    suspend fun updateProduct(
        @Body product: Product,
        @Header("Authorization") token: String
    ): ApiResponse<Product>

    @PUT("product/delete")
    suspend fun deleteProduct(
        @Body product: Product,
        @Header("Authorization") token: String
    ): ApiResponse<Nothing>
    */
}
