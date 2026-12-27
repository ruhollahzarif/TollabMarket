package ir.ruhollahzarif.tollabmarket.domain.model

import kotlin.Long

data class User (
    var id: Long = 0,
    var phoneNumber: String = "",
    var password: String = "",
    var userType: UserType = UserType.Customer,
    var profile: Profile = Profile(),
)