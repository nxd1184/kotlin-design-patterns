package dev.stevennguyen.abstractdocument.domain

import dev.stevennguyen.abstractdocument.Document
import dev.stevennguyen.abstractdocument.domain.enumerable.Property

interface HasType : Document {
    fun getType(): String? = get(Property.TYPE) as? String
}