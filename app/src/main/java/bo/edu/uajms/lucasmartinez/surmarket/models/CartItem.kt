package bo.edu.uajms.lucasmartinez.surmarket.models

data class CartItem(
    val id: Int,
    val name: String,
    val unitPrice: Double,
    var quantity: Int,
    val imageResId: Int = 0,
    val category: String = ""
) {
    val totalPrice: Double
        get() = unitPrice * quantity
}
