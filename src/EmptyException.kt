
/*
*Project: Hispanic Foods
*Created by: Juan Medina
*/
class EmptyException(agent: String) : LoginException(agent) {
    override fun getErrorMessage(): String = "$agent $COMPLEMENT_MESSAGE"

    companion object {
        private const val COMPLEMENT_MESSAGE= "is Empty, this field is required"
    }
}