


abstract class LoginException(protected val agent: String) : Exception() {
    abstract fun getErrorMessage(): String
}