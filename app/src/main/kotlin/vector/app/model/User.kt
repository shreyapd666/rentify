package vector.app.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "users")
data class User(
    @Id
    val userId: String? = null,

    val name: String,
    val email: String,
    val phoneNumber: String?,
    val passwordHash: String,

    val userRating: Double? = null,

    // Reference IDs
    val addressIds: List<String> = emptyList(),
    val favorites: List<String> = emptyList() // product IDs
)
