package artifact
class Potion(
    name:String,
    power: Int,
    rarity: String,
    val effectDuration: Int,
    val isConsumable: Boolean
) : MagicItem(name, power, rarity)
 {
     override fun describe() {
         print("$name - Сила: $power, Редкость: $rarity")
         print(", Длительность: ${effectDuration}сек")
         println(if (isConsumable) ", Одноразовое" else ", Многоразовое")
     }

     override fun use(): String {
         return if (isConsumable) {
             "Вы выпили $name. Эффект длится $effectDuration секунд"
         } else {
             "Вы использовали $name. Можно использовать повторно"
         }
     }
}