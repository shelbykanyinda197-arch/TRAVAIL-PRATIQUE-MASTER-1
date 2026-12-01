class Product(
    val computerType: String,
    val price: Double
) {
    fun getDiscountRate(): Double {
        return when (computerType.lowercase()) {
            "lenovo" -> 0.20
            "dell" -> 0.10
            "hp" -> 0.15
            "acer" -> 0.0
            else -> 0.0
        }
    }

    fun discountedPrice(): Double {
        return price * (1.0 - getDiscountRate())
    }

    fun afficher() {
        val reductionPercent = (getDiscountRate() * 100).toInt()
        val finalPrice = discountedPrice()
        println(
            "Marque : $computerType | Prix initial : ${"%.2f".format(price)} USD  | " +
                "Reduction : -$reductionPercent% | Prix final : ${"%.2f".format(finalPrice)} USD"
        )
    }
}

fun main() {
    val computersMap = listOf(
        mapOf("computer_type" to "Lenovo", "price" to 1000.00),
        mapOf("computer_type" to "Dell", "price" to 800.00),
        mapOf("computer_type" to "HP", "price" to 1200.00),
        mapOf("computer_type" to "Acer", "price" to 600.00)
    )  
    
    for (item in computersMap) {
        val product = Product(
            computerType = item["computer_type"] as String,
            price = (item["price"] as Number).toDouble()
        )
        product.afficher()
    }
}

