package vector.app.service

import vector.app.model.SubscriptionModel
import vector.app.repository.SubscriptionModelRepository
import org.springframework.stereotype.Service

@Service
class SubscriptionModelService(private val subscriptionModelRepository: SubscriptionModelRepository) {

    fun getAllSubscriptions(): List<SubscriptionModel> = subscriptionModelRepository.findAll()

    fun getSubscriptionById(id: String): SubscriptionModel? = subscriptionModelRepository.findById(id).orElse(null)

    fun createSubscription(subscription: SubscriptionModel): SubscriptionModel =
        subscriptionModelRepository.save(subscription)

    fun updateSubscription(id: String, updatedSubscription: SubscriptionModel): SubscriptionModel? {
        val existingSub = subscriptionModelRepository.findById(id)
        return if (existingSub.isPresent) {
            val subToUpdate = existingSub.get().copy(
                userId = updatedSubscription.userId,
                months = updatedSubscription.months,
                prices = updatedSubscription.prices
            )
            subscriptionModelRepository.save(subToUpdate)
        } else null
    }

    fun deleteSubscription(id: String): Boolean {
        if (subscriptionModelRepository.existsById(id)) {
            subscriptionModelRepository.deleteById(id)
            return true
        }
        return false
    }
}
