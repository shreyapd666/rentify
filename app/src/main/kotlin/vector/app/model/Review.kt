package vector.app.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.time.Instant

@Document(collection = "reviews")
data class Review(
    @Id
    val reviewId: String? = null,

    val productId: String,
    val userId: String,
    val reviewRating: Int,
    val reviewText: String?,
    val reviewPhotos: List<String> = emptyList(),
    val createdAt: Instant = Instant.now()
)
