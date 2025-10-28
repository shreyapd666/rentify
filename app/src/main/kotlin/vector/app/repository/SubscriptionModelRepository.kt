package vector.app.repository

import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository
import vector.app.model.SubscriptionModel

@Repository
interface SubscriptionModelRepository : MongoRepository<SubscriptionModel, String>
