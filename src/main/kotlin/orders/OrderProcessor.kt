package orders

fun processOrder(order: Order): String {
    when(order.status){
        is OrderStatus.Cancelled -> return "Order ${order.id} is cancelled: ${(order.status as OrderStatus.Cancelled).reason}"
        OrderStatus.Created -> return "Order ${order.id} is new"
        OrderStatus.Paid -> return "Order ${order.id} is paid"
    }
}
