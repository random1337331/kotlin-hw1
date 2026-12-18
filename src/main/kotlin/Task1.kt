fun main() {
    val amount = 10000
    val commissionPercent = 0.0075
    val minCommission = 35

    val calculatedCommission = (amount * commissionPercent).toInt()
    val commission = if (calculatedCommission < minCommission) minCommission else calculatedCommission

    println("Комиссия за перевод $amount руб. составит $commission руб.")
}
