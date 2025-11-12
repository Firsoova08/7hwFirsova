package transport

import transport.Boat
import transport.Dragon
import transport.Horse
import transport.Teleport

fun main(){
    //1
    val transports: List<Transport> = listOf(
        Horse("Буцефал", 60, 2),
        Dragon("Смауг", 120, 3),
        Boat("Быстрая ладья", 30, 6),
        Teleport("Портал магов", 1000, 4)
    )
    for (transport in transports) {
        transport.describe()
        transport.move()
        transport.specialAbility()
    }

    transports.forEach { transport ->
        print("${transport.name}: ")
        transport.specialAbility()
    }
    val fastestTransport = transports.maxByOrNull { it.speed }
    fastestTransport?.let {
        println("Самый быстрый: ${it.name} со скоростью ${it.speed}")
        it.describe()
    }
    val mostCapaciousTransport = transports.maxByOrNull { it.capacity }
    mostCapaciousTransport?.let {
        println("Самый вместительный: ${it.name} с вместимостью ${it.capacity} персонажей")
        it.describe()
    }
    transports.forEach { transport ->
        print("${transport.name} - ")
        transport.move()
    }

}