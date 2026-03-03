package entities

import enums.CardStatus

class Card(val number: String, var status: CardStatus) {
    fun isBlocked(): Boolean = status == CardStatus.BLOCKED
}