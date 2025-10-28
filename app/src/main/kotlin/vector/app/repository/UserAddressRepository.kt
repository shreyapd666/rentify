package vector.app.repository

import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository
import vector.app.model.UserAddress

@Repository
interface UserAddressRepository : MongoRepository<UserAddress, String>