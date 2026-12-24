package ir.ruhollahzarif.tollabmarket.data.remote.dto

data class ApiResponse<T>(
    val data: T? = null,
    val status: Int = 1,
    val message: String = ""
    )
