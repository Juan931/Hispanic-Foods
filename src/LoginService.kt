
object LoginService {
    private const val LOCAL_USERNAME = "juan"
    private const val LOCAL_PASSWORD = "123456"

    private const val PROPERTY_USERNAME = "User Name"
    private const val PROPERTY_PASSWORD = "Password"

    fun login(username: String, password: String, response: (String) -> Unit) {
        checkUsername(username)
        checkPassword(password)

        if (username == LOCAL_USERNAME && password == LOCAL_PASSWORD) {
            response(username)
        }
    }

    private fun checkUsername(username: String) {
        if (username.isEmpty()) throw EmptyException(PROPERTY_USERNAME)
        if (username != LOCAL_USERNAME) throw IncorrectException(PROPERTY_USERNAME)
    }

    private fun checkPassword(password: String) {
        if (password.isEmpty()) throw EmptyException(PROPERTY_PASSWORD)
        if (password != LOCAL_PASSWORD) throw IncorrectException(PROPERTY_PASSWORD)
    }
}