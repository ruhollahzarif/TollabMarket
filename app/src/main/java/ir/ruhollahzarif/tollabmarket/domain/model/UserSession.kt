package ir.ruhollahzarif.tollabmarket.domain.model

data class UserSession(
    val user: User,
    val token: String
){
    fun toLocalUser(): LocalUser{
        return LocalUser(
            userId = user.id,
            profileId = user.profile.id,
            phoneNumber = user.phoneNumber,
            fullName = user.profile.fullName,
            address = user.profile.address,
            streetNumber = user.profile.streetNumber,
            unitNumber = user.profile.unitNumber,
            image = user.profile.image,
            token = token
        )
    }
}