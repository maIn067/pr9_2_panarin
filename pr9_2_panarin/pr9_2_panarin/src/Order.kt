package entities

import enums.OrderStatus

class Order(val id: String, val amount: Double, var status: OrderStatus)