

private lateinit var payString: String

fun initPayment(price: Float) {
    println("Buena elección, el total es \$$price USD.")
    processPaymentRecursive(price)
}

fun processPaymentRecursive(price: Float) {
    requestPayment(price)
    val change = makePayment(convertPayToFloat(payString), price)
    if (change < 0) {
        processPaymentRecursive(change * - 1)
    } else {
        println("Su cambio es: \$$change\n¡Disfrute su comida!")
        showEndMessage()
    }
}

fun requestPayment(price: Float) {
    println("Falta \$$price USD por pagar, ingrese el pago(solo números):")
    payString = readln()
}

private fun makePayment(payFloat: Float, price: Float): Float {
    return payFloat - price
}

private fun convertPayToFloat(payString: String): Float {
    return try {
        payString.toFloat()
    } catch (e: Exception) {
        0f
    }
}