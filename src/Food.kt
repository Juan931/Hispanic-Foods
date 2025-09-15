

data class Food(val name: String,
                val price: Float,
                val code: String) {
    override fun toString(): String {
        return "Platillo: $name - Code: $code"
    }
}
