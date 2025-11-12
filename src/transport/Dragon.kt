package transport

class Dragon(name: String, speed: Int, capacity: Int) : Transport(name, speed, capacity) {
    override fun describe() {
        println("$name - могучее крылатое существо, скорость: $speed, вместимость: $capacity персонажей")
    }

    override fun move() {
        println("$name летит высоко над землёй")
    }

    override fun specialAbility() {
        println("$name дышит огнём и перевозит героя по воздуху")
    }
}