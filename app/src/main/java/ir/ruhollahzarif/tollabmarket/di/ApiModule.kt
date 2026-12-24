package ir.ruhollahzarif.tollabmarket.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ir.ruhollahzarif.tollabmarket.data.remote.api.FavoriteApi
import ir.ruhollahzarif.tollabmarket.data.remote.api.OrderApi
import ir.ruhollahzarif.tollabmarket.data.remote.api.ProductApi
import ir.ruhollahzarif.tollabmarket.data.remote.api.ProductCategoryApi
import ir.ruhollahzarif.tollabmarket.data.remote.api.SliderApi
import ir.ruhollahzarif.tollabmarket.data.remote.api.UserApi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {

    // Android emulator host alias; the backend runs locally on port 8080.
    private const val BASE_URL = "https://10.0.2.2:8080/api/"

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    @Singleton
    fun provideUserApi(retrofit: Retrofit): UserApi = retrofit.create(UserApi::class.java)

    @Provides
    @Singleton
    fun provideFavoriteApi(retrofit: Retrofit): FavoriteApi = retrofit.create(FavoriteApi::class.java)

    @Provides
    @Singleton
    fun provideOrderApi(retrofit: Retrofit): OrderApi = retrofit.create(OrderApi::class.java)

    @Provides
    @Singleton
    fun provideProductApi(retrofit: Retrofit): ProductApi = retrofit.create(ProductApi::class.java)

    @Provides
    @Singleton
    fun provideProductCategoryApi(retrofit: Retrofit): ProductCategoryApi =
        retrofit.create(ProductCategoryApi::class.java)

    @Provides
    @Singleton
    fun provideSliderApi(retrofit: Retrofit): SliderApi = retrofit.create(SliderApi::class.java)
}

