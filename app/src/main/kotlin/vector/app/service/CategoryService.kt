package vector.app.service

import vector.app.model.Category
import vector.app.repository.CategoryRepository
import org.springframework.stereotype.Service

@Service
class CategoryService(private val categoryRepository: CategoryRepository) {

    fun getAllCategories(): List<Category> = categoryRepository.findAll()

    fun getCategoryById(id: String): Category? = categoryRepository.findById(id).orElse(null)

    fun createCategory(category: Category): Category = categoryRepository.save(category)

    fun updateCategory(id: String, updatedCategory: Category): Category? {
        val existingCategory = categoryRepository.findById(id)
        return if (existingCategory.isPresent) {
            val categoryToUpdate = existingCategory.get().copy(
                categoryName = updatedCategory.categoryName
            )
            categoryRepository.save(categoryToUpdate)
        } else null
    }

    fun deleteCategory(id: String): Boolean {
        if (categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id)
            return true
        }
        return false
    }
}
