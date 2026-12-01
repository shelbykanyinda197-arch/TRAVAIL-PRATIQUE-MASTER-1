class Product(
    val name: String,
    val prix: Double
) {
    fun afficher() {
        println("Produit : $name | Prix : ${"%.2f".format(prix)} FC")
    }
}
fun main() {
    val articlesMap = listOf(
        mapOf("name" to "T-shirt", "prix" to 10000),
        mapOf("name" to "Valise", "prix" to 50000),
        mapOf("name" to "Pantalon", "prix" to 100000)
    )

    for (item in articlesMap) {                         
        val product = Product(
            name = item["name"] as String,
            prix = (item["prix"] as Number).toDouble()
        )
        product.afficher()
    }
}




