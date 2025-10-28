package vector.app.controller

import org.springframework.web.bind.annotation.*
import vector.app.model.SubscriptionModel
import vector.app.service.SubscriptionModelService

@RestController
@RequestMapping("/api/subscriptions")
@CrossOrigin
class SubscriptionModelController(private val subscriptionModelService: SubscriptionModelService) {

    @GetMapping
    fun getAllSubscriptions(): List<SubscriptionModel> = subscriptionModelService.getAllSubscriptions()

    @GetMapping("/{id}")
    fun getSubscriptionById(@PathVariable id: String): SubscriptionModel? =
        subscriptionModelService.getSubscriptionById(id)

    @PostMapping
    fun createSubscription(@RequestBody subscription: SubscriptionModel): SubscriptionModel =
        subscriptionModelService.createSubscription(subscription)

    @PutMapping("/{id}")
    fun updateSubscription(@PathVariable id: String, @RequestBody updatedSubscription: SubscriptionModel): SubscriptionModel? =
        subscriptionModelService.updateSubscription(id, updatedSubscription)

    @DeleteMapping("/{id}")
    fun deleteSubscription(@PathVariable id: String): String =
        if (subscriptionModelService.deleteSubscription(id)) "Subscription deleted successfully" else "Subscription not found"
}
