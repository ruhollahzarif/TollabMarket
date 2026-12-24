package ir.ruhollahzarif.tollabmarket.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ir.ruhollahzarif.tollabmarket.data.repository.FavoriteRepositoryImpl
import ir.ruhollahzarif.tollabmarket.data.repository.LocalCartRepositoryImpl
import ir.ruhollahzarif.tollabmarket.data.repository.LocalUserRepositoryImpl
import ir.ruhollahzarif.tollabmarket.data.repository.OrderRepositoryImpl
import ir.ruhollahzarif.tollabmarket.data.repository.ProductCategoryRepositoryImpl
import ir.ruhollahzarif.tollabmarket.data.repository.ProductRepositoryImpl
import ir.ruhollahzarif.tollabmarket.data.repository.SliderRepositoryImpl
import ir.ruhollahzarif.tollabmarket.data.repository.UserRepositoryImpl
import ir.ruhollahzarif.tollabmarket.domain.repository.FavoriteRepository
import ir.ruhollahzarif.tollabmarket.domain.repository.LocalCartRepository
import ir.ruhollahzarif.tollabmarket.domain.repository.LocalUserRepository
import ir.ruhollahzarif.tollabmarket.domain.repository.OrderRepository
import ir.ruhollahzarif.tollabmarket.domain.repository.ProductCategoryRepository
import ir.ruhollahzarif.tollabmarket.domain.repository.ProductRepository
import ir.ruhollahzarif.tollabmarket.domain.repository.SliderRepository
import ir.ruhollahzarif.tollabmarket.domain.repository.UserRepository

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindUserRepository(implementation: UserRepositoryImpl): UserRepository

    @Binds
    abstract fun bindFavoriteRepository(implementation: FavoriteRepositoryImpl): FavoriteRepository

    @Binds
    abstract fun bindOrderRepository(implementation: OrderRepositoryImpl): OrderRepository

    @Binds
    abstract fun bindProductRepository(implementation: ProductRepositoryImpl): ProductRepository

    @Binds
    abstract fun bindProductCategoryRepository(
        implementation: ProductCategoryRepositoryImpl
    ): ProductCategoryRepository

    @Binds
    abstract fun bindSliderRepository(implementation: SliderRepositoryImpl): SliderRepository

    @Binds
    abstract fun bindCartRepository(implementation: LocalCartRepositoryImpl): LocalCartRepository

    @Binds
    abstract fun bindLocalUserRepository(
        implementation: LocalUserRepositoryImpl
    ): LocalUserRepository
}
