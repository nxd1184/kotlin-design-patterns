package dev.stevennguyen.abstractdocument.domain

import dev.stevennguyen.abstractdocument.AbstractDocument
import dev.stevennguyen.abstractdocument.domain.enumerable.Property

class Car (
    properties: Map<Property, Any>
) : AbstractDocument(properties), HasModel, HasParts, HasPrice