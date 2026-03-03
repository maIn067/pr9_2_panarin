package entities
import enums.CardStatus
class Administrator(name: String) : User(name) {
    fun blockCardIfLimitExceeded(card: Card, limit: Double, amount: Double) {
        if (amount > limit) {
            card.status = CardStatus.BLOCKED
            println("Админ $name: Карта заблокирована (превышение лимита $limit)")
        }
    }
}