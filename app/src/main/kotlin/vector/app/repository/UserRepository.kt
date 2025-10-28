package vector.app.repository

import org.springframework.data.mongodb.repository.MongoRepository
import vector.app.model.User

interface UserRepository : MongoRepository<User, String> {
    fun findByEmail(email: String): User?
}