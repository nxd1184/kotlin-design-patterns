package dev.stevennguyen.abstractdocument.domain

import dev.stevennguyen.abstractdocument.Document
import dev.stevennguyen.abstractdocument.domain.enumerable.Property

interface HasModel : Document {
    fun getModel(): String? = get(Property.MODEL) as? String
}