package artifact

fun main(){
    //2
    val fireSword = Weapon("Огненный клинок", 25, "Rare",
        "огонь", false)
    val healthPotion = Potion("Зелье здоровья", 15, "Common",
        30, true)
    val elvenAmulet = Relic("Эльфийский амулет", 50, "Epic",
        "эльфийское", 3)
    val artifacts: List<MagicItem> = listOf(
        fireSword,
        healthPotion,
        elvenAmulet
    )
    artifacts.forEach { artifact ->
        artifact.describe()
    }
    artifacts.forEach { artifact ->
        println("${artifact.name}: ${artifact.use()}")
    }
    val strongestArtifact = artifacts.maxByOrNull { it.power }
    strongestArtifact?.let {
        println("Самый сильный: ${it.name} с силой ${it.power}")
        it.describe()
    }
}