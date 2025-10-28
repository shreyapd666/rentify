package vector.app.repository

import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository
import vector.app.model.Product

@Repository
interface ProductRepository : MongoRepository<Product, String>