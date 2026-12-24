package ir.ruhollahzarif.tollabmarket.domain.model

data class Profile(
    var id: Long = 0,
    var fullName: String = "",
    var address: String = "",
    var streetNumber: String = "",
    var unitNumber: String = "",
    var image: String = "",
)