package vector.app.service

import vector.app.model.Review
import vector.app.repository.ReviewRepository
import org.springframework.stereotype.Service

@Service
class ReviewService(private val reviewRepository: ReviewRepository) {

    fun getAllReviews(): List<Review> = reviewRepository.findAll()

    fun getReviewById(id: String): Review? = reviewRepository.findById(id).orElse(null)

    fun createReview(review: Review): Review = reviewRepository.save(review)

    fun updateReview(id: String, updatedReview: Review): Review? {
        val existingReview = reviewRepository.findById(id)
        return if (existingReview.isPresent) {
            val reviewToUpdate = existingReview.get().copy(
                reviewRating = updatedReview.reviewRating,
                reviewText = updatedReview.reviewText,
                reviewPhotos = updatedReview.reviewPhotos,
                userId = updatedReview.userId
            )
            reviewRepository.save(reviewToUpdate)
        } else null
    }

    fun deleteReview(id: String): Boolean {
        if (reviewRepository.existsById(id)) {
            reviewRepository.deleteById(id)
            return true
        }
        return false
    }
}
