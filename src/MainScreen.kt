

private lateinit var username: String
private lateinit var password: String

fun main() {
    loginRecursive()
}

private fun loginRecursive() {
    requestCredentials()
    try {
        LoginService.login(username, password) { username ->
            println("Hello $username, your welcome!")
            showMenu()
        }
    } catch (e: LoginException) {
        println("${e.getErrorMessage()}\n").also { loginRecursive() }
    }
}

fun requestCredentials() {
    println("Enter your User Name:")
    username = readln()
    println("Enter yor Password: ")
    password = readln()
}
