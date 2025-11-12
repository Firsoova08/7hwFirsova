package artifact

open class MagicItem(
    val name: String,
    val power: Int,
    val rarity: String
) {
    open fun describe(){
        println("$name - Сила: $power, Редкость: $rarity")
    }
    open fun use(): String {
        return "$name использован. Базовый эффект: сила $power"
    }
}