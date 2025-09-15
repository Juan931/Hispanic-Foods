


fun showMenu() {
    println("\nSeleccione un platillo\nIngrese el código(si no coincide, se terminará el proceso de compra):")
    LocalDatabase.getAllSortedFoods().forEach { food ->
        println(food)
    }
    selectFood()
}

private fun selectFood() {
    val code = readln()
    val selectedFood = LocalDatabase.searchFoodByCode(code)
    evaluateResponse(selectedFood)
}

private fun evaluateResponse(selectedFood: Food?) {
    if (selectedFood != null) {
        initPayment(selectedFood.price)
    } else {
        showEndMessage()
    }
}

fun showEndMessage() {
    println("Gracias por su visita, vuelva pronto :)")
}
