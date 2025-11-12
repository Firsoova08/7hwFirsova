package transport

class Teleport(name: String, speed: Int, capacity: Int) : Transport(name, speed, capacity) {
    override fun describe() {
        println("$name - магическое средство передвижения, скорость: $speed, вместимость: $capacity персонажей")
    }

    override fun move() {
        println("$name мгновенно перемещается в другое место")
    }

    override fun specialAbility() {
        println("$name нужна мана для активации, мгновенное перемещение")
    }
}