package dev.stevennguyen.abstractdocument

import dev.stevennguyen.abstractdocument.domain.enumerable.Property
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class AbstractDocumentTest {
    private val key = Property.UNKNOWN
    companion object {
        private const val TEST_VALUE = "test-value"
    }

    private class DocumentImplementation (properties: Map<Property, Any>) : AbstractDocument(properties)

    @Test
    fun shouldPutAndGetValue() {
        val document = DocumentImplementation(emptyMap())
        document.put(key, TEST_VALUE)
        assertEquals(TEST_VALUE, document.get(key))
    }

    @Test
    fun shouldRetrieveChildren() {
        val children = listOf(mapOf<Property, Any>(), mapOf())
        val document = DocumentImplementation(emptyMap())
        document.put(key, children)
        val retrievedChildren = document.children(key, ::DocumentImplementation)
        assertNotNull(children)
        assertEquals(2, retrievedChildren.count())
    }

    @Test
    fun shouldIncludePropsInToString() {
        val document = DocumentImplementation(mapOf(key to TEST_VALUE))
        assertTrue(document.toString().contains(key.toString()))
        assertTrue(document.toString().contains(TEST_VALUE))
    }

    @Test
    fun shouldHandleExceptionDuringConstruction() {
        val invalidProperties = null

        assertThrows<NullPointerException> { DocumentImplementation(invalidProperties!!) }
    }

    @Test
    fun shouldPutAndGetNestedDocument() {
        val nestedDocument = DocumentImplementation(mapOf(key to TEST_VALUE))
        val document = DocumentImplementation(mapOf(key to nestedDocument))

        val retrievedNestedDocument = document.get(key) as? DocumentImplementation

        assertNotNull(retrievedNestedDocument)
        assertEquals(TEST_VALUE, retrievedNestedDocument.get(key))

    }

    @Test
    fun shouldUpdateExistingValue() {
        val document = DocumentImplementation(mapOf(key to TEST_VALUE))

        assertEquals(TEST_VALUE, document.get(key))

        document.put(key, "new-value")
        assertEquals("new-value", document.get(key))
    }
}