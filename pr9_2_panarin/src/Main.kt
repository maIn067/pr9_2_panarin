import entities.Account
import entities.Card
import entities.Order
import enums.CardStatus
import enums.OrderStatus
import aliases.ClientAlias
import aliases.AdminAlias

fun main() {
    try{
        //Создание клиента
        println("РЕГИСТРАЦИЯ КЛИЕНТА")
        print("Введите имя клиента: ")
        val clientName = readln()
        print("Введите начальный баланс счета: ")
        val initialBalance = readln().toDouble()
        print("Введите номер карты: ")
        val cardNumber = readln()
        // Создание объектов
        val account = Account("ACC${(1000..9999).random()}", initialBalance)
        val card = Card(cardNumber, CardStatus.ACTIVE)
        val client = ClientAlias(clientName, account, card)
        println("\nКлиент $clientName зарегистрирован")
        println("Номер счета: ${account.id}")
        println("Баланс: ${account.balance}")
        println("Карта: ${card.number}")
        println()
        //Создание администратора
        val admin = AdminAlias("Администратор")

        //Счет получателя
        val receiverAccount = Account("ACC9999", 500.0)
        while (true) {
            println("\nМЕНЮ")
            println("1. Оплатить заказ")
            println("2. Сделать перевод на другой счет")
            println("3. Заблокировать карту (сам клиент)")
            println("4. Закрыть счет")
            println("5. Админ: заблокировать карту за превышение")
            println("6. Показать информацию")
            println("0. Выход")
            print("Выберите действие: ")

            when (readln().toIntOrNull()) {
                1 -> {
                    println("\nОПЛАТА ЗАКАЗА")
                    print("Сумма заказа: ")
                    val amount = readln().toDouble()
                    val order = Order("ORD${(100..999).random()}", amount, OrderStatus.PENDING)
                    client.payOrder(order)
                    println("Статус заказа: ${order.status}")
                }
                2 -> {
                    println("\nПЕРЕВОД НА ДРУГОЙ СЧЕТ")
                    println("Счет получателя: ${receiverAccount.id} (баланс: ${receiverAccount.balance})")
                    print("Сумма перевода: ")
                    val amount = readln().toDouble()
                    client.makePayment(receiverAccount, amount)
                    println("Ваш баланс: ${account.balance}")
                    println("Баланс получателя: ${receiverAccount.balance}")
                }
                3 -> {
                    println("\nБЛОКИРОВКА КАРТЫ")
                    client.blockCard()
                }
                4 -> {
                    println("\nЗАКРЫТИЕ СЧЕТА")
                    client.closeAccount()
                }
                5 -> {
                    println("\nАДМИНИСТРАТОР: БЛОКИРОВКА ЗА ПРЕВЫШЕНИЕ")
                    print("Введите лимит: ")
                    val limit = readln().toDouble()
                    print("Введите сумму попытки платежа: ")
                    val amount = readln().toDouble()
                    admin.blockCardIfLimitExceeded(card, limit, amount)
                }
                6 -> {
                    println("\nИНФОРМАЦИЯ")
                    println("Клиент: ${client.name}")
                    println("Счет: ${account.id}  Баланс: ${account.balance}  Активен: ${account.isActive}")
                    println("Карта: ${card.number}  Статус: ${card.status}")
                    println("Счет получателя: ${receiverAccount.id}  Баланс: ${receiverAccount.balance}")
                }
                0 -> {
                    println("\nВыход из системы. До свидания!")
                    break
                }
                else -> println("Неверный ввод. Попробуйте снова.")
            }
        }
    }catch (e: NumberFormatException){
        println("Вы ввели не тот тип данных, который ожидался")
    }

}