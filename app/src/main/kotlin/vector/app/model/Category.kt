package vector.app.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "categories")
data class Category(
    @Id
    val categoryId: String? = null,
    val categoryName: String
)
