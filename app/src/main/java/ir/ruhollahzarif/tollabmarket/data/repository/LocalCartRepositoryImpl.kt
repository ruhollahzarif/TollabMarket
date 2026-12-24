package ir.ruhollahzarif.tollabmarket.data.repository

import ir.ruhollahzarif.tollabmarket.data.local.dao.CartDao
import ir.ruhollahzarif.tollabmarket.domain.model.LocalCart
import ir.ruhollahzarif.tollabmarket.domain.repository.LocalCartRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class LocalCartRepositoryImpl @Inject constructor(
    private val dao: CartDao
) : LocalCartRepository {
    override fun getCarts(): Flow<List<LocalCart>> = dao.getAllCartItem()

    override suspend fun addCart(cart: LocalCart) = dao.insertCart(cart)

    override suspend fun updateCart(cart: LocalCart) = dao.updateCart(cart)

    override suspend fun deleteCart(cart: LocalCart) = dao.deleteCart(cart)

    override suspend fun deleteAll() = dao.deleteAll()
}

