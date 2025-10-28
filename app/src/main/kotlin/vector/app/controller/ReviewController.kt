package vector.app.controller

import org.springframework.web.bind.annotation.*
import vector.app.model.Review
import vector.app.service.ReviewService

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin
class ReviewController(private val reviewService: ReviewService) {

    @GetMapping
    fun getAllReviews(): List<Review> = reviewService.getAllReviews()

    @GetMapping("/{id}")
    fun getReviewById(@PathVariable id: String): Review? = reviewService.getReviewById(id)

    @PostMapping
    fun createReview(@RequestBody review: Review): Review = reviewService.createReview(review)

    @PutMapping("/{id}")
    fun updateReview(@PathVariable id: String, @RequestBody updatedReview: Review): Review? =
        reviewService.updateReview(id, updatedReview)

    @DeleteMapping("/{id}")
    fun deleteReview(@PathVariable id: String): String =
        if (reviewService.deleteReview(id)) "Review deleted successfully" else "Review not found"
}
