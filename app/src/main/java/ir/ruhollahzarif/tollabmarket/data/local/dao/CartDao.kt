package ir.ruhollahzarif.tollabmarket.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import ir.ruhollahzarif.tollabmarket.domain.model.LocalCart
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {

    @Insert
    suspend fun insertCart(cart: LocalCart)

    @Query("SELECT * FROM LocalCart")
    fun getAllCartItem(): Flow<List<LocalCart>>

    @Update
    suspend fun updateCart(cart: LocalCart)

    @Delete
    suspend fun deleteCart(cart: LocalCart)

    @Query("DELETE FROM LocalCart")
    suspend fun deleteAll()

}