package vector.app.service

import vector.app.model.Product
import vector.app.repository.ProductRepository
import org.springframework.stereotype.Service

@Service
class ProductService(private val productRepository: ProductRepository) {

    fun getAllProducts(): List<Product> = productRepository.findAll()

    fun getProductById(id: String): Product? = productRepository.findById(id).orElse(null)

    fun createProduct(product: Product): Product = productRepository.save(product)

    fun updateProduct(id: String, updatedProduct: Product): Product? {
        val existingProduct = productRepository.findById(id)
        return if (existingProduct.isPresent) {
            val productToUpdate = existingProduct.get().copy(
                productName = updatedProduct.productName,
                productDescription = updatedProduct.productDescription,
                productPhotos = updatedProduct.productPhotos,
                categoryId = updatedProduct.categoryId,
                addressId = updatedProduct.addressId,
                userId = updatedProduct.userId,
                subscriptionModelId = updatedProduct.subscriptionModelId,
                productRating = updatedProduct.productRating,
                productReview = updatedProduct.productReview
            )
            productRepository.save(productToUpdate)
        } else null
    }

    fun deleteProduct(id: String): Boolean {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id)
            return true
        }
        return false
    }
}
