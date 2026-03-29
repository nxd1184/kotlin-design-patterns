package dev.stevennguyen.abstractdocument.domain

import dev.stevennguyen.abstractdocument.Document
import dev.stevennguyen.abstractdocument.domain.enumerable.Property

interface HasParts : Document {
    fun getParts(): Sequence<Part> =
        children(Property.PARTS, ::Part)
}