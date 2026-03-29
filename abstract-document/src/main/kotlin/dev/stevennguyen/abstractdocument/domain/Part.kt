package dev.stevennguyen.abstractdocument.domain

import dev.stevennguyen.abstractdocument.AbstractDocument
import dev.stevennguyen.abstractdocument.domain.enumerable.Property

class Part(
    properties: Map<Property, Any>
) : AbstractDocument(properties), HasType, HasModel, HasPrice