package ir.ruhollahzarif.tollabmarket.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import ir.ruhollahzarif.tollabmarket.data.local.dao.CartDao
import ir.ruhollahzarif.tollabmarket.data.local.dao.UserDao
import ir.ruhollahzarif.tollabmarket.data.local.AppDatabase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "tollab_market.db")
            .build()

    @Provides
    fun provideCartDao(database: AppDatabase): CartDao = database.cartDao()

    @Provides
    fun provideUserDao(database: AppDatabase): UserDao = database.userDao()
}

