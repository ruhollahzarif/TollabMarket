package ir.ruhollahzarif.tollabmarket.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import ir.ruhollahzarif.tollabmarket.domain.model.LocalUser
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Insert
    suspend fun insertUser(data: LocalUser)

    @Query("SELECT * FROM LocalUser limit 1")
    fun getCurrentUser(): Flow<LocalUser?>

    @Query("delete from LocalUser")
    suspend fun deleteAll()

}