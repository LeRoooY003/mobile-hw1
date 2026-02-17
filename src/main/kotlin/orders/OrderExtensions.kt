package orders

fun Order.applyDiscount(
    discountPercent: Int,
    logger: ((String) -> Unit)? = null
) {
    for (product in products.toList()) {

        removeProductById(product.id)
        val newPrice = product.price * (100 - discountPercent) / 100
        val discountedProduct = product.copy(price = newPrice)
        addProduct(discountedProduct)
        logger?.invoke("Applied discount to ${product.name}")
    }

}
