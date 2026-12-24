package ir.ruhollahzarif.tollabmarket.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class LocalCart(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var productId: Long = 0,
    var name: String = "",
    var price: Long = 0,
    var image: String = "",
    var isAvailable: Boolean = true,
    var quantity: Int = 0,
)
