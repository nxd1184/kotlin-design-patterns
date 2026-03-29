package dev.stevennguyen.abstractdocument.domain

import dev.stevennguyen.abstractdocument.Document
import dev.stevennguyen.abstractdocument.domain.enumerable.Property

interface HasPrice : Document {
    fun getPrice(): Double? = get(Property.PRICE) as? Double
}