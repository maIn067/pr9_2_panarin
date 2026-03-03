import entities.Account
import services.PaymentService
fun main() {
    try{
            val service = PaymentService()
            println("регистрация клиентов")
            println()
            print("имя клиента 1: ")
            val name1 = readln().trim()
            print("начальный баланс: ")
            val balance1 = readln().toDoubleOrNull() ?: 1000.0
            print("номер карты: ")
            val card1 = readln().trim()
            val client1 = service.registerClient(name1, balance1, card1)
            println()
            print("имя клиента 2: ")
            val name2 = readln().trim()
            print("начальный баланс: ")
            val balance2 = readln().toDoubleOrNull() ?: 500.0
            print("номер карты: ")
            val card2 = readln().trim()
            val client2 = service.registerClient(name2, balance2, card2)
            println()
            print("имя администратора: ")
            val adminName = readln().trim()
            val admin = service.registerAdmin(adminName)
            println()
            val receiverAccount = Account("ACC9999", 0.0)
            while (true) {
                    println()
                    println("меню")
                    println("1. оплатить заказ")
                    println("2. сделать перевод")
                    println("3. заблокировать карту (сам)")
                    println("4. закрыть счет")
                    println("5. админ: блокировка за превышение")
                    println("6. информация о клиентах")
                    println("7. статистика")
                    println("8. история транзакций")
                    println("0. выход")
                    print("выбери действие: ")

                    when (readln().toIntOrNull()) {
                            1 -> {
                                    println()
                                    println("клиенты:")
                                    println("1. ${client1.name}")
                                    println("2. ${client2.name}")
                                    print("выбери клиента: ")
                                    val choice = readln().toIntOrNull()
                                    print("сумма заказа: ")
                                    val amount = readln().toDoubleOrNull() ?: 0.0
                                    when (choice) {
                                            1 -> service.processPayment(client1, amount)
                                            2 -> service.processPayment(client2, amount)
                                            else -> println("неверный выбор")
                                    }
                            }
                            2 -> {
                                    println()
                                    println("клиенты:")
                                    println("1. ${client1.name}")
                                    println("2. ${client2.name}")
                                    print("выбери отправителя: ")
                                    val sender = readln().toIntOrNull()
                                    print("сумма перевода: ")
                                    val amount = readln().toDoubleOrNull() ?: 0.0
                                    when (sender) {
                                            1 -> service.processTransfer(client1, receiverAccount, amount)
                                            2 -> service.processTransfer(client2, receiverAccount, amount)
                                            else -> println("неверный выбор")
                                    }
                            }
                            3 -> {
                                    println()
                                    println("клиенты:")
                                    println("1. ${client1.name}")
                                    println("2. ${client2.name}")
                                    print("выбери клиента: ")
                                    val choice = readln().toIntOrNull()
                                    when (choice) {
                                            1 -> service.processSelfBlock(client1)
                                            2 -> service.processSelfBlock(client2)
                                            else -> println("неверный выбор")
                                    }
                            }
                            4 -> {
                                    println()
                                    println("клиенты:")
                                    println("1. ${client1.name}")
                                    println("2. ${client2.name}")
                                    print("выбери клиента: ")
                                    val choice = readln().toIntOrNull()
                                    when (choice) {
                                            1 -> service.processCloseAccount(client1)
                                            2 -> service.processCloseAccount(client2)
                                            else -> println("неверный выбор")
                                    }
                            }
                            5 -> {
                                    println()
                                    println("клиенты:")
                                    println("1. ${client1.name}")
                                    println("2. ${client2.name}")
                                    print("выбери клиента для проверки: ")
                                    val choice = readln().toIntOrNull()
                                    print("лимит: ")
                                    val limit = readln().toDoubleOrNull() ?: 0.0
                                    print("сумма попытки: ")
                                    val amount = readln().toDoubleOrNull() ?: 0.0
                                    when (choice) {
                                            1 -> service.processBlockByAdmin(admin, client1.card, limit, amount)
                                            2 -> service.processBlockByAdmin(admin, client2.card, limit, amount)
                                            else -> println("неверный выбор")
                                    }
                            }
                            6 -> {
                                    println()
                                    println("информация о клиентах")
                                    println(service.getClientInfo(client1))
                                    println(service.getClientInfo(client2))
                                    println("счет получателя: ${receiverAccount.id} | баланс: ${receiverAccount.balance}")
                            }
                            7 -> {
                                    println()
                                    println("статистика")
                                    println("всего транзакций: ${service.getTotalTransactions()}")
                                    println("активных клиентов: ${service.getActiveClientsCount()}")
                                    println("заблокированных карт: ${service.getBlockedCardsCount()}")
                                    println("общий баланс: ${service.getTotalBalance()}")
                            }
                            8 -> {
                                    println()
                                    println("история транзакций")
                                    service.getTransactionHistory().forEachIndexed { i, t ->
                                            println("${i + 1}. $t")
                                    }
                            }
                            0 -> {
                                    println("Всего доброго, пользователь")
                                    break
                            }
                            else -> println("неверный выбор")
                    }
            }
    }catch (e: NumberFormatException){
        println("Вы ввели не тот тип данных, который ожидался")
    }

}