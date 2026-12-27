package ir.ruhollahzarif.tollabmarket.domain.result

data class RepositoryResult<T>(
    val data: T? = null,
    val status: Int = 1,
    val message: String = ""
) {
    val isSuccess: Boolean
        get() = status == 1

    fun <R> map(transform: (T) -> R): RepositoryResult<R> = RepositoryResult(
        data = data?.let(transform),
        status = status,
        message = message
    )
}

data class PageData<T>(
    val content: List<T> = emptyList(),
    val totalPages: Int = 0,
    val totalElements: Long = 0,
    val number: Int = 0,
    val size: Int = 0,
    val numberOfElements: Int = 0,
    val first: Boolean = false,
    val last: Boolean = false,
    val empty: Boolean = true
)
