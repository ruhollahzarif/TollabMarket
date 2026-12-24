package ir.ruhollahzarif.tollabmarket.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class LocalUser(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var userId: Long? = 0,
    var profileId: Long?,
    var phoneNumber: String = "",
    var fullName: String = "",
    var address: String = "",
    var streetNumber: String = "",
    var unitNumber: String = "",
    var image: String = "",
    var token: String? = null
)