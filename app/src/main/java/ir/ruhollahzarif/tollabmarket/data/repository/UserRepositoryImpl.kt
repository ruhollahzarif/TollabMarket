package ir.ruhollahzarif.tollabmarket.data.repository

import ir.ruhollahzarif.tollabmarket.data.remote.api.UserApi
import ir.ruhollahzarif.tollabmarket.data.remote.dto.LoginRequestDto
import ir.ruhollahzarif.tollabmarket.data.remote.dto.UserDto
import ir.ruhollahzarif.tollabmarket.domain.model.User
import ir.ruhollahzarif.tollabmarket.domain.repository.UserRepository
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult
import ir.ruhollahzarif.tollabmarket.domain.result.UserSession
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val api: UserApi
) : BaseRepository(), UserRepository {

    override suspend fun getProfile(token: String): RepositoryResult<User> =
        safeApiCall { api.getProfile(prepareToken(token)) }.map { it.getUser() }

    override suspend fun register(user: User): RepositoryResult<User> {
        val userDto = UserDto(user).apply { userType = user.userType }
        return safeApiCall { api.register(userDto) }.map { it.getUser() }
    }

    override suspend fun login(phoneNumber: String, password: String): RepositoryResult<UserSession> =
        safeApiCall { api.login(LoginRequestDto(phoneNumber, password)) }
            .map { UserSession(user = it.getUser(), token = it.token) }

    override suspend fun updateUser(user: User, token: String): RepositoryResult<User> {
        val userDto = UserDto(user).apply { userType = user.userType }
        return safeApiCall { api.updateUser(userDto, prepareToken(token)) }.map { it.getUser() }
    }

    override suspend fun changePassword(
        user: User,
        newPassword: String,
        repeatPassword: String,
        token: String
    ): RepositoryResult<User> {
        val userDto = UserDto(user).apply {
            userType = user.userType
            this.newPassword = newPassword
            this.repeatPassword = repeatPassword
        }
        return safeApiCall { api.changePassword(userDto, prepareToken(token)) }.map { it.getUser() }
    }
}

