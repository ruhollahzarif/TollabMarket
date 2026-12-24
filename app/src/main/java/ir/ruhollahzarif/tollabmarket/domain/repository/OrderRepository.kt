package ir.ruhollahzarif.tollabmarket.domain.repository

import ir.ruhollahzarif.tollabmarket.domain.model.Order
import ir.ruhollahzarif.tollabmarket.domain.result.PageData
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult

interface OrderRepository {
    suspend fun getAllUserOrders(
        userId: Long,
        pageNumber: Int,
        pageSize: Int,
        token: String
    ): RepositoryResult<PageData<Order>>

    suspend fun getOrderById(id: Long, token: String): RepositoryResult<Order>
    suspend fun gotoPayment(order: Order): RepositoryResult<String>
}
