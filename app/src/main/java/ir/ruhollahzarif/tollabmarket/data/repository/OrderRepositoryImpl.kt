package ir.ruhollahzarif.tollabmarket.data.repository

import ir.ruhollahzarif.tollabmarket.data.remote.api.OrderApi
import ir.ruhollahzarif.tollabmarket.domain.model.Order
import ir.ruhollahzarif.tollabmarket.domain.repository.OrderRepository
import ir.ruhollahzarif.tollabmarket.domain.result.PageData
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult
import javax.inject.Inject

class OrderRepositoryImpl @Inject constructor(
    private val api: OrderApi
) : BaseRepository(), OrderRepository {

    override suspend fun getAllUserOrders(
        userId: Long,
        pageNumber: Int,
        pageSize: Int,
        token: String
    ): RepositoryResult<PageData<Order>> = safeApiCall {
        api.getAllUserOrders(userId, pageNumber, pageSize, prepareToken(token))
    }

    override suspend fun getOrderById(id: Long, token: String): RepositoryResult<Order> =
        safeApiCall { api.getOrderById(id, prepareToken(token)) }

    override suspend fun gotoPayment(order: Order): RepositoryResult<String> =
        safeApiCall { api.gotoPayment(order) }

}

