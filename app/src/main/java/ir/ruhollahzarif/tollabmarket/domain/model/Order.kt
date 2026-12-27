package ir.ruhollahzarif.tollabmarket.domain.model

data class Order (
    var id: Long = 0,
    var status: OrderStatus = OrderStatus.PENDING,
    var authority: String = "",     //شناسه پرداخت
    var refId: Long = 0,
    var totalPrice: Long = 0,
    var code: Int = 0,
    var cardPan: String = "",
    var cardHash: String = "",
    var phone: String = "",
    var addDate: String = "",
    var paymentDate: String = "",
    var custom: String = "",
    var feeType: String = "",
    var fee: Int = 0,
    var user: User = User(),
    var orderItems: List<OrderItem> = emptyList()
    )