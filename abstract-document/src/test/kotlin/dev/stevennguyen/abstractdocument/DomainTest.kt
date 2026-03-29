package dev.stevennguyen.abstractdocument

import dev.stevennguyen.abstractdocument.domain.Car
import dev.stevennguyen.abstractdocument.domain.Part
import dev.stevennguyen.abstractdocument.domain.enumerable.Property
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class DomainTest {
    companion object {
        private const val TEST_PART_TYPE = "test-part-type"
        private const val TEST_PART_MODEL = "test-part-model"
        private const val TEST_PART_PRICE = 100.0

        private const val TEST_CAR_MODEL = "test-car-model"
        private const val TEST_CAR_PRICE = 10000.0
    }


    @Test
    fun shouldConstructPart() {
        val partProperties = mapOf(
            Property.TYPE to TEST_PART_TYPE,
            Property.MODEL to TEST_PART_MODEL,
            Property.PRICE to TEST_PART_PRICE
        )

        val part = Part(partProperties)

        assert(part.getType() == TEST_PART_TYPE)
        assert(part.getModel() == TEST_PART_MODEL)
        assert(part.getPrice() == TEST_PART_PRICE)
    }

    @Test
    fun shouldConstructCar() {
        val carProperties = mapOf(
            Property.MODEL to TEST_CAR_MODEL,
            Property.PRICE to TEST_CAR_PRICE,
            Property.PARTS to listOf(
                mapOf<Property, Any>(), mapOf()
            )
        )

        val car = Car(carProperties)
        assertEquals(TEST_CAR_MODEL, car.getModel())
        assertEquals(TEST_CAR_PRICE, car.getPrice())
        assertEquals(2, car.getParts().count())
    }

}