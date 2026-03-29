package dev.stevennguyen.abstractdocument

import dev.stevennguyen.abstractdocument.domain.Car
import dev.stevennguyen.abstractdocument.domain.enumerable.Property

class App {
    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            println("Constructing parts and car")

            val wheelProperties = mapOf(
                Property.TYPE to "wheel",
                Property.MODEL to "15C",
                Property.PRICE to 100.00

            )

            val doorProperties = mapOf(
                Property.TYPE to "door",
                Property.MODEL to "Lambo",
                Property.PRICE to 300.00
            )

            val carProperties = mapOf(
                Property.MODEL to "300SL",
                Property.PRICE to 10000.00,
                Property.PARTS to listOf(wheelProperties, doorProperties)
            )

            val car = Car(carProperties)

            println("Here is our car")
            println("-> model: ${car.get(Property.MODEL)}")
            println("-> price: ${car.get(Property.PRICE)}")
            println("-> parts:")
            car.getParts().forEach { println("    -> ${it.getType() ?: "unknown"}/${it.getModel() ?: "unknown"}/${it.getPrice() ?: "unknown"}") }
        }
    }
}