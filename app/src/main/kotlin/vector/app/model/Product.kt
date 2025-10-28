package vector.app.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "products")
data class Product(
    @Id
    val productId: String? = null,

    val subscriptionModelId: String?,
    val productName: String,
    val productDescription: String,
    val productPhotos: List<String> = emptyList(),
    val categoryId: String,
    val addressId: String?,
    val userId: String, // owner
    val productRating: Double? = null,
    val productReview: List<String> = emptyList()
)
