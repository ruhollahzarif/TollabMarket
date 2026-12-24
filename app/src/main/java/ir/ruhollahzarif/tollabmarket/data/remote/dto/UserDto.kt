package ir.ruhollahzarif.tollabmarket.data.remote.dto

import ir.ruhollahzarif.tollabmarket.domain.model.LocalUser
import ir.ruhollahzarif.tollabmarket.domain.model.Profile
import ir.ruhollahzarif.tollabmarket.domain.model.User
import ir.ruhollahzarif.tollabmarket.domain.model.UserType


data class UserDto(
    var id: Long = 0,
    var phoneNumber: String = "",
    var password: String = "",
    var userType: UserType = UserType.Customer,
    var newPassword: String = "",
    var repeatPassword: String = "",
    var profileId: Long = 0,
    var fullName: String = "",
    var address: String = "",
    var streetNumber: String = "",
    var unitNumber: String = "",
    var image: String = "",
    var token: String = ""
) {

    constructor(user: User) : this(
        id = user.id,
        phoneNumber = user.phoneNumber,
        password = user.password,
        profileId = user.profile.id,
        fullName = user.profile.fullName,
        address = user.profile.address,
        streetNumber = user.profile.streetNumber,
        unitNumber = user.profile.unitNumber,
        image = user.profile.image
    )

    fun getUser(): User {
        return User(
            id,
            phoneNumber,
            password,
            userType,
            getProfile()
        )
    }

    fun getLocalUser(): LocalUser {
        return LocalUser(
            0,
            id,
            profileId,
            phoneNumber,
            fullName,
            address,
            streetNumber,
            unitNumber,
            image,
            token
        )
    }

    fun getProfile(): Profile {
        return Profile(
            profileId,
            fullName,
            address,
            streetNumber,
            unitNumber,
            image
        )
    }
}
