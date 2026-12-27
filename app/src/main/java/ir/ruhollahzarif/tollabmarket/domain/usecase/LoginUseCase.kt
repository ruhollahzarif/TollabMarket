package ir.ruhollahzarif.tollabmarket.domain.usecase

import ir.ruhollahzarif.tollabmarket.domain.model.UserSession
import ir.ruhollahzarif.tollabmarket.domain.repository.LocalUserRepository
import ir.ruhollahzarif.tollabmarket.domain.repository.UserRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val userRepository: UserRepository,
    private val localUserRepository: LocalUserRepository
) {
    suspend operator fun invoke(
        phoneNumber: String,
        password: String
    ): Result<UserSession> {

        val response = userRepository.login(phoneNumber, password)

        if (response.status != 1) {
            return Result.failure(Exception(response.message))
        }

        val userSession = response.data
            ?: return Result.failure(Exception("Login data is empty"))

        localUserRepository.saveUser(userSession.toLocalUser())

        return Result.success(userSession)
    }
}
