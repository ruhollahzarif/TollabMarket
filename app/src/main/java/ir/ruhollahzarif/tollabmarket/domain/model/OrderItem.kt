package ir.ruhollahzarif.tollabmarket.domain.model

data class OrderItem(
    var id: Long = 0,
    var order: Order? = null,
    var product: Product = Product(),
    var quantity: Long = 0
    )