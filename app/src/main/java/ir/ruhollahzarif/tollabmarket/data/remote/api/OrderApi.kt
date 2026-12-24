package ir.ruhollahzarif.tollabmarket.data.remote.api

import ir.ruhollahzarif.tollabmarket.data.remote.dto.ApiResponse
import ir.ruhollahzarif.tollabmarket.domain.model.Order
import ir.ruhollahzarif.tollabmarket.domain.result.PageData
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface OrderApi {

    @GET("order/user/{userId}")
    suspend fun getAllUserOrders(
        @Path("userId") userId: Long,
        @Query("pageNumber") pageNumber: Int,
        @Query("pageSize") pageSize: Int,
        @Header("Authorization") token: String
    ): ApiResponse<PageData<Order>>

    @GET("order/{id}")
    suspend fun getOrderById(
        @Path("id") id: Long,
        @Header("Authorization") token: String
    ): ApiResponse<Order>

    @POST("order/gotoPayment")
    suspend fun gotoPayment(
        @Body order: Order
    ): ApiResponse<String>

    /*
    @PUT("order/update")
    suspend fun updateOrder(
        @Body order: Order,
        @Header("Authorization") token: String
    ): ApiResponse<Order>

    @PUT("order/delete")
    suspend fun deleteOrder(
        @Body order: Order,
        @Header("Authorization") token: String
    ): ApiResponse<Nothing>
    */
}
