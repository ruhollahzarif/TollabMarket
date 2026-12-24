package ir.ruhollahzarif.tollabmarket.data.repository

import ir.ruhollahzarif.tollabmarket.data.SessionManager
import ir.ruhollahzarif.tollabmarket.data.remote.dto.ApiResponse
import ir.ruhollahzarif.tollabmarket.domain.result.RepositoryResult
import javax.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException

open class BaseRepository(
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) {

    @Inject
    lateinit var sessionManager: SessionManager

    protected fun prepareToken(token: String): String {
        val value = token.trim()
        return if (value.startsWith("Bearer ", ignoreCase = true)) value else "Bearer $value"
    }

    protected suspend fun <T> safeApiCall(
        apiCall: suspend () -> ApiResponse<T>
    ): RepositoryResult<T> = withContext(dispatcher) {
        try {
            val response = apiCall()
            RepositoryResult(
                data = response.data,
                status = response.status,
                message = response.message
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (e is HttpException && (e.code() == 401 || e.code() == 417)) {
                sessionManager.logout()
            }
            RepositoryResult(status = 0, message = e.message ?: "Request failed")
        }
    }
}
