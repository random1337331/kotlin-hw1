fun main() {
    val amount = 15000
    val isRegularCustomer = true

    var total = when {
        amount <= 1000 -> amount.toDouble()
        amount <= 10000 -> (amount - 100).toDouble()
        else -> amount * 0.95
    }

    if (isRegularCustomer) {
        total *= 0.99
    }

    println("Итоговая стоимость покупки: ${total.toInt()} руб.")
}
