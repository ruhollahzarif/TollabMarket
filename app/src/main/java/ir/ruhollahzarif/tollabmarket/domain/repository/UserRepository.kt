package ir.ruhollahzarif.tollabmarket.domain.repository

import ir.ruhollahzarif.tollabmarket.domain.model.User
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult
import ir.ruhollahzarif.tollabmarket.domain.result.UserSession

interface UserRepository {
    suspend fun getProfile(token: String): RepositoryResult<User>
    suspend fun register(user: User): RepositoryResult<User>
    suspend fun login(phoneNumber: String, password: String): RepositoryResult<UserSession>
    suspend fun updateUser(user: User, token: String): RepositoryResult<User>
    suspend fun changePassword(
        user: User,
        newPassword: String,
        repeatPassword: String,
        token: String
    ): RepositoryResult<User>
}
