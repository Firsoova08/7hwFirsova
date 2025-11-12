package artifact

class Weapon(
    name: String,
    power: Int,
    rarity: String,
    val damageType: String,
    val isTwoHanded: Boolean
) : MagicItem(name, power, rarity) {
    override fun describe() {
        print("$name - Сила: $power, Редкость: $rarity")
        print(", Тип урона: $damageType")
        println(if (isTwoHanded) ", Двуручное" else ", Одноручное")
    }

    override fun use(): String {
        return "Наносит $damageType урон силой $power"
    }
}