package vector.app.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "subscription_models")
data class SubscriptionModel(
    @Id
    val subscriptionModelId: String? = null,

    val userId: String, // creator/owner
    val months: List<Int>,
    val prices: List<Double>
)
