package vector.app.controller

import org.springframework.web.bind.annotation.*
import vector.app.model.Category
import vector.app.service.CategoryService

@RestController
@RequestMapping("/api/categories")
@CrossOrigin
class CategoryController(private val categoryService: CategoryService) {

    @GetMapping
    fun getAllCategories(): List<Category> = categoryService.getAllCategories()

    @GetMapping("/{id}")
    fun getCategoryById(@PathVariable id: String): Category? = categoryService.getCategoryById(id)

    @PostMapping
    fun createCategory(@RequestBody category: Category): Category = categoryService.createCategory(category)

    @PutMapping("/{id}")
    fun updateCategory(@PathVariable id: String, @RequestBody updatedCategory: Category): Category? =
        categoryService.updateCategory(id, updatedCategory)

    @DeleteMapping("/{id}")
    fun deleteCategory(@PathVariable id: String): String =
        if (categoryService.deleteCategory(id)) "Category deleted successfully" else "Category not found"
}
