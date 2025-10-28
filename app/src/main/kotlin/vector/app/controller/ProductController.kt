package vector.app.controller

import org.springframework.web.bind.annotation.*
import vector.app.model.Product
import vector.app.service.ProductService

@RestController
@RequestMapping("/api/products")
@CrossOrigin
class ProductController(private val productService: ProductService) {

    // Get all products
    @GetMapping
    fun getAllProducts(): List<Product> = productService.getAllProducts()

    // Get a product by ID
    @GetMapping("/{id}")
    fun getProductById(@PathVariable id: String): Product? = productService.getProductById(id)

    // Create a new product
    @PostMapping
    fun createProduct(@RequestBody product: Product): Product = productService.createProduct(product)

    // Update an existing product
    @PutMapping("/{id}")
    fun updateProduct(@PathVariable id: String, @RequestBody updatedProduct: Product): Product? =
        productService.updateProduct(id, updatedProduct)

    // Delete a product
    @DeleteMapping("/{id}")
    fun deleteProduct(@PathVariable id: String): String =
        if (productService.deleteProduct(id)) "Product deleted successfully" else "Product not found"
}
