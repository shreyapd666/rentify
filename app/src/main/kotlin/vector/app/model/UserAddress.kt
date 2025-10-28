package vector.app.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "user_addresses")
data class UserAddress(
    @Id
    val addressId: String? = null,

    val userId: String,
    val addressLine: String,
    val city: String,
    val state: String,
    val pincode: String,
    val isDefault: Boolean = false
)
