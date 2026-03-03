package entities

import enums.OrderStatus
import enums.CardStatus

class Client(name: String, val account: Account, val card: Card) : User(name) {

    fun payOrder(order: Order) {
        if (card.isBlocked()) {
            println("Клиент $name: Оплата невозможна, карта заблокирована")
            return
        }
        if (account.balance >= order.amount) {
            account.balance -= order.amount
            order.status = OrderStatus.PAID
            println("Клиент $name: Заказ на сумму ${order.amount} оплачен")
        } else {
            println("Клиент $name: Недостаточно средств")
        }
    }

    fun makePayment(toAccount: Account, amount: Double) {
        if (card.isBlocked()) {
            println("Клиент $name: Платеж невозможен, карта заблокирована")
            return
        }
        if (account.balance >= amount) {
            account.balance -= amount
            toAccount.balance += amount
            println("Клиент $name: Платеж на сумму $amount выполнен на счет ${toAccount.id}")
        } else {
            println("Клиент $name: Недостаточно средств")
        }
    }

    fun blockCard() {
        card.status = CardStatus.BLOCKED
        println("Клиент $name: Карта заблокирована")
    }

    fun closeAccount() {
        account.isActive = false
        card.status = CardStatus.BLOCKED
        println("Клиент $name: Счет закрыт, карта заблокирована")
    }
}