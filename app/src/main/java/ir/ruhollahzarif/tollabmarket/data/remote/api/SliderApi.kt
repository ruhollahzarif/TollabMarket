package ir.ruhollahzarif.tollabmarket.data.remote.api

import ir.ruhollahzarif.tollabmarket.data.remote.dto.ApiResponse
import ir.ruhollahzarif.tollabmarket.domain.model.Slider
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PUT
import retrofit2.http.POST
import retrofit2.http.Path

interface SliderApi {

    @GET("slider")
    suspend fun getAllSliders(): ApiResponse<List<Slider>>

    @GET("slider/{id}")
    suspend fun getSliderById(
        @Path("id") id: Long
    ): ApiResponse<Slider>

    /*
    @POST("slider/insert")
    suspend fun insertSlider(
        @Body slider: Slider,
        @Header("Authorization") token: String
    ): ApiResponse<Slider>

    @PUT("slider/update")
    suspend fun updateSlider(
        @Body slider: Slider,
        @Header("Authorization") token: String
    ): ApiResponse<Slider>

    @PUT("slider/delete")
    suspend fun deleteSlider(
        @Body slider: Slider,
        @Header("Authorization") token: String
    ): ApiResponse<Nothing>
    */
}
