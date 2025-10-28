package vector.app.service

import vector.app.model.User
import vector.app.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(private val userRepository: UserRepository) {

    fun getAllUsers(): List<User> = userRepository.findAll()

    fun getUserById(id: String): User? = userRepository.findById(id).orElse(null)

    fun createUser(user: User): User = userRepository.save(user)

    fun updateUser(id: String, updatedUser: User): User? {
        val existingUser = userRepository.findById(id)
        return if (existingUser.isPresent) {
            val userToUpdate = existingUser.get().copy(
                name = updatedUser.name,
                email = updatedUser.email,
                phoneNumber = updatedUser.phoneNumber,
                addressIds = updatedUser.addressIds,
                passwordHash = updatedUser.passwordHash,
                favorites = updatedUser.favorites,
                userRating = updatedUser.userRating
            )
            userRepository.save(userToUpdate)
        } else null
    }

    fun deleteUser(id: String): Boolean {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id)
            return true
        }
        return false
    }
}
