package services
import entities.Client
import entities.Administrator
import entities.Account
import entities.Card
import entities.Order
import enums.CardStatus
import enums.OrderStatus
class PaymentService {
    private val clients = mutableListOf<Client>()
    private val admins = mutableListOf<Administrator>()
    private val transactions = mutableListOf<String>()
    fun registerClient(name: String, initialBalance: Double, cardNumber: String): Client {
        val account = Account("ACC${(1000..9999).random()}", initialBalance)
        val card = Card(cardNumber, CardStatus.ACTIVE)
        val client = Client(name, account, card)
        clients.add(client)
        transactions.add("Клиент $name зарегистрирован, счет ${account.id}, баланс $initialBalance")
        return client
    }
    fun registerAdmin(name: String): Administrator {
        val admin = Administrator(name)
        admins.add(admin)
        return admin
    }
    fun processPayment(client: Client, orderAmount: Double): Order {
        val order = Order("ORD${(100..999).random()}", orderAmount, OrderStatus.PENDING)
        client.payOrder(order)
        transactions.add("Платеж: ${client.name} заказ $orderAmount - ${order.status}")
        return order
    }
    fun processTransfer(client: Client, toAccount: Account, amount: Double) {
        client.makePayment(toAccount, amount)
        transactions.add("Перевод: ${client.name} -> ${toAccount.id} сумма $amount")
    }
    fun processBlockByAdmin(admin: Administrator, card: Card, limit: Double, amount: Double) {
        admin.blockCardIfLimitExceeded(card, limit, amount)
        transactions.add("Админ ${admin.name} заблокировал карту ${card.number} (превышение $amount > $limit)")
    }
    fun processSelfBlock(client: Client) {
        client.blockCard()
        transactions.add("Клиент ${client.name} сам заблокировал карту")
    }
    fun processCloseAccount(client: Client) {
        client.closeAccount()
        transactions.add("Клиент ${client.name} закрыл счет")
    }
    fun getClientInfo(client: Client): String {
        return "${client.name} | Счет: ${client.account.id} | Баланс: ${client.account.balance} | Активен: ${client.account.isActive} | Карта: ${client.card.number} | Статус: ${client.card.status}"
    }
    fun getTransactionHistory(): List<String> = transactions
    fun getTotalTransactions(): Int = transactions.size
    fun getTotalBalance(): Double = clients.sumOf { it.account.balance }
    fun getActiveClientsCount(): Int = clients.count { it.account.isActive }
    fun getBlockedCardsCount(): Int = clients.count { it.card.status == CardStatus.BLOCKED }
}