package ir.ruhollahzarif.tollabmarket.data.repository

import ir.ruhollahzarif.tollabmarket.data.local.dao.UserDao
import ir.ruhollahzarif.tollabmarket.domain.model.LocalUser
import ir.ruhollahzarif.tollabmarket.domain.repository.LocalUserRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class LocalUserRepositoryImpl @Inject constructor(
    private val dao: UserDao
) : LocalUserRepository {
    override fun getCurrentUser(): Flow<LocalUser?> = dao.getCurrentUser()

    override suspend fun saveUser(localUser: LocalUser) {
        dao.deleteAll()
        dao.insertUser(localUser)
    }

    override suspend fun deleteAll() = dao.deleteAll()
}

