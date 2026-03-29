package dev.stevennguyen.abstractdocument

import dev.stevennguyen.abstractdocument.domain.enumerable.Property

abstract class AbstractDocument (properties: Map<Property, Any>
) : Document {

    private val documentProperties = mutableMapOf<Property, Any>()

    init {
        documentProperties.putAll(properties)
    }

    override fun put(key: Property, value: Any) {
        documentProperties[key] = value
    }

    override fun get(key: Property): Any? {
        return documentProperties[key]
    }

    override fun <T> children(key: Property, constructor: (Map<Property, Any>) -> T
    ): Sequence<T> where T : Document {
        val list = get(key) as? List<Map<Property, Any>> ?: return emptySequence()
        return list.asSequence().map(constructor)
    }

    override fun toString(): String {
        val builder = StringBuilder()
        builder.append(this::class.java.name).append("[")

        val documentProperties = this.documentProperties

        val numProperties = documentProperties.size

        var currentPropertyIndex = 0

        for ((key, value) in documentProperties) {
            builder.append(key).append("=").append(value)

            if (currentPropertyIndex < numProperties - 1) {
                builder.append(", ")
            }

            currentPropertyIndex++
        }

        builder.append("]")

        return builder.toString()
    }
}