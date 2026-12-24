package ir.ruhollahzarif.tollabmarket.domain.repository

import ir.ruhollahzarif.tollabmarket.domain.model.LocalCart
import kotlinx.coroutines.flow.Flow

interface LocalCartRepository {
    fun getCarts(): Flow<List<LocalCart>>
    suspend fun addCart(cart: LocalCart)
    suspend fun updateCart(cart: LocalCart)
    suspend fun deleteCart(cart: LocalCart)
    suspend fun deleteAll()
}
