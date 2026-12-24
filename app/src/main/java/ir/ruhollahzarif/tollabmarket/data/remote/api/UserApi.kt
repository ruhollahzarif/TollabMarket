package ir.ruhollahzarif.tollabmarket.data.remote.api

import ir.ruhollahzarif.tollabmarket.data.remote.dto.ApiResponse
import ir.ruhollahzarif.tollabmarket.data.remote.dto.LoginRequestDto
import ir.ruhollahzarif.tollabmarket.data.remote.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT

interface UserApi {

    @GET("user")
    suspend fun getProfile(
        @Header("Authorization") token: String
    ): ApiResponse<UserDto>

    @POST("user/register")
    suspend fun register(
        @Body userDto: UserDto
    ): ApiResponse<UserDto>

    @POST("user/login")
    suspend fun login(
        @Body userDto: LoginRequestDto
    ): ApiResponse<UserDto>


    @PUT("user/update")
    suspend fun updateUser(
        @Body userDto: UserDto,
        @Header("Authorization") token: String
    ): ApiResponse<UserDto>

    @PUT("user/changePassword")
    suspend fun changePassword(
        @Body userDto: UserDto,
        @Header("Authorization") token: String
    ): ApiResponse<UserDto>
}