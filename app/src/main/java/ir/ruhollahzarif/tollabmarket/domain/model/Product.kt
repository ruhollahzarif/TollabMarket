package ir.ruhollahzarif.tollabmarket.domain.model

data class Product(
    var id: Long = 0,
    var name: String = "",
    var price: Long = 0,
    var category: ProductCategory? = null,
    var description: String = "",
    var image: String = "",
    var isAvailable: Boolean = true,
    var quantity: Long = 0,
)