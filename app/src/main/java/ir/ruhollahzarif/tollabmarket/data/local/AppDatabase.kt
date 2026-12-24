package ir.ruhollahzarif.tollabmarket.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import ir.ruhollahzarif.tollabmarket.data.local.dao.CartDao
import ir.ruhollahzarif.tollabmarket.data.local.dao.UserDao
import ir.ruhollahzarif.tollabmarket.domain.model.LocalCart
import ir.ruhollahzarif.tollabmarket.domain.model.LocalUser

@Database(
    version = 1,
    entities = [LocalUser::class, LocalCart::class]
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun cartDao(): CartDao
}