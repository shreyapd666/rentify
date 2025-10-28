package vector.app.controller

import org.springframework.web.bind.annotation.*
import vector.app.model.User
import vector.app.service.UserService

@RestController
@RequestMapping("/api/users")
@CrossOrigin
class UserController(private val userService: UserService) {

    @GetMapping
    fun getAllUsers(): List<User> = userService.getAllUsers()

    @GetMapping("/{id}")
    fun getUserById(@PathVariable id: String): User? = userService.getUserById(id)

    @PostMapping
    fun createUser(@RequestBody user: User): User = userService.createUser(user)

    @PutMapping("/{id}")
    fun updateUser(@PathVariable id: String, @RequestBody updatedUser: User): User? =
        userService.updateUser(id, updatedUser)

    @DeleteMapping("/{id}")
    fun deleteUser(@PathVariable id: String): String =
        if (userService.deleteUser(id)) "User deleted successfully" else "User not found"
}
