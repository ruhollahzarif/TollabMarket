package ir.ruhollahzarif.tollabmarket.data

import ir.ruhollahzarif.tollabmarket.domain.repository.LocalUserRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionManager @Inject constructor(
    private val localUserRepository: LocalUserRepository
) {
    suspend fun logout() {
        localUserRepository.deleteAll()
    }
}
