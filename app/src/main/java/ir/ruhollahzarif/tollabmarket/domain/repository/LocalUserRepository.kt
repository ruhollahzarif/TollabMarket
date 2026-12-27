package ir.ruhollahzarif.tollabmarket.domain.repository

import ir.ruhollahzarif.tollabmarket.domain.model.LocalUser
import kotlinx.coroutines.flow.Flow

interface LocalUserRepository {
    fun getCurrentUser(): Flow<LocalUser?>
    suspend fun saveUser(localUser: LocalUser)
    suspend fun deleteAll()
}
