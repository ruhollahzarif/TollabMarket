package ir.ruhollahzarif.tollabmarket.domain.model


class Favorite (
    var id: Long = 0,
    var user: User? = null,
    var product: Product? = null
    )