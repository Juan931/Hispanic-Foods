


class IncorrectException(agent: String) : LoginException(agent) {
    override fun getErrorMessage(): String = "$agent $COMPLEMENT_MESSAGE"

    companion object {
        private const val COMPLEMENT_MESSAGE = "is incorrect"
    }
}