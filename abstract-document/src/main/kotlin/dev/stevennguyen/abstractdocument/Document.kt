package dev.stevennguyen.abstractdocument

import dev.stevennguyen.abstractdocument.domain.enumerable.Property


interface Document {

    /**
     * Puts the value related to the key.
     *
     * @param key element key
     * @param value element value
     */
    fun put(key: Property, value: Any)

    /**
     * Gets the value for the key.
     *
     * @param key element key
     * @return value or null
     */
    fun get(key: Property): Any?

    fun <T> children(key: Property, constructor: (Map<Property, Any>) -> T
    ): Sequence<T> where T : Document
}