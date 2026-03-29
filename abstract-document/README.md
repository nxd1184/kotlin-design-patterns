# Abstract Document Pattern in Kotlin

## Intent of Abstract Document Design Pattern

The Abstract Document design pattern is a structural design pattern that provides a consistent way to handle hierarchical and tree-like data structures by defining a common interface for various document types. It separates the core document structure from specific data formats, enabling dynamic updates and simplified maintenance.

## Detailed Explanation of Abstract Document Pattern with Real-World Examples

The Abstract Document design pattern allows dynamic handling of non-static properties. This pattern uses the concept of traits to enable type safety and separate properties of different classes into a set of interfaces.

### Real-world Example

> Consider a library system implementing the Abstract Document design pattern, where books can have diverse formats and attributes: physical books, eBooks, and audiobooks. Each format has unique properties, such as page count for physical books, file size for eBooks, and duration for audiobooks. The Abstract Document design pattern allows the library system to manage these diverse formats flexibly. By using this pattern, the system can store and retrieve properties dynamically, without needing a rigid structure for each book type, making it easier to add new formats or attributes in the future without significant changes to the codebase.

### In Plain Words

> Abstract Document pattern allows attaching properties to objects without them knowing about it.

### Wikipedia Says

> An object-oriented structural design pattern for organizing objects in loosely typed key-value stores and exposing the data using typed views. The purpose of the pattern is to achieve a high degree of flexibility between components in a strongly typed language where new properties can be added to the object-tree on the fly, without losing the support of type-safety. The pattern makes use of traits to separate different properties of a class into different interfaces.

## Programmatic Example of Abstract Document Pattern in Kotlin

Consider a car that consists of multiple parts. However, we don't know if the specific car really has all the parts, or just some of them. Our cars are dynamic and extremely flexible.

### Base Classes

Let's first define the base interface `Document` and abstract class `AbstractDocument`. They basically make the object hold a property map and any amount of child objects.

```kotlin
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

abstract class AbstractDocument(properties: Map<Property, Any>) : Document {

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
    
    // Other properties and methods...
}
```

### Property Enum and Trait Interfaces

Next we define an enum `Property` and a set of interfaces for type, price, model and parts. This allows us to create a static-looking interface to our `Car` class.

```kotlin
enum class Property {
    PARTS,
    TYPE,
    PRICE,
    MODEL,
    UNKNOWN,
}

interface HasType : Document {
    fun getType(): String? = get(Property.TYPE) as? String
}

interface HasPrice : Document {
    fun getPrice(): Double? = get(Property.PRICE) as? Double
}

interface HasModel : Document {
    fun getModel(): String? = get(Property.MODEL) as? String
}

interface HasParts : Document {
    fun getParts(): Sequence<Part> =
        children(Property.PARTS, ::Part)
}

class Part(
    properties: Map<Property, Any>
) : AbstractDocument(properties), HasType, HasModel, HasPrice
```

### Car Implementation

Now we are ready to introduce the `Car`.

```kotlin
class Car(
    properties: Map<Property, Any>
) : AbstractDocument(properties), HasModel, HasParts, HasPrice
```

### Full Example

And finally here's how we construct and use the `Car` in a full example.

```kotlin
fun main(args: Array<String>) {
    println("Constructing parts and car")

    val wheelProperties = mapOf(
        Property.TYPE to "wheel",
        Property.MODEL to "15C",
        Property.PRICE to 100.00
    )

    val doorProperties = mapOf(
        Property.TYPE to "door",
        Property.MODEL to "Lambo",
        Property.PRICE to 300.00
    )

    val carProperties = mapOf(
        Property.MODEL to "300SL",
        Property.PRICE to 10000.00,
        Property.PARTS to listOf(wheelProperties, doorProperties)
    )

    val car = Car(carProperties)

    println("Here is our car")
    println("-> model: ${car.getModel()}")
    println("-> price: ${car.getPrice()}")
    println("-> parts:")
    car.getParts().forEach { 
        println("    -> ${it.getType()}/${it.getModel()}/${it.getPrice()}") 
    }
}
```

### Program Output

```
Constructing parts and car
Here is our car
-> model: 300SL
-> price: 10000.0
-> parts:
    -> wheel/15C/100.0
    -> door/Lambo/300.0
```

## Kotlin-Specific Features

This Kotlin implementation leverages several language features that make the pattern more concise and expressive:

- **Nullable types**: Using `String?` and `Double?` for safe null handling instead of Java's `Optional`
- **Smart casts**: The `as?` safe cast operator for type checking
- **Sequences**: Using Kotlin's `Sequence` instead of Java's `Stream` for lazy evaluation
- **Default interface methods**: Cleaner syntax for default implementations in interfaces
- **Extension functions**: Could be used to further enhance the pattern
- **Data classes**: Could be used for immutable property maps
- **Elvis operator**: For concise null handling (e.g., `?: "unknown"`)

## When to Use the Abstract Document Pattern

The Abstract Document design pattern is especially beneficial in scenarios requiring management of different document types that share some common attributes or behaviors, but also have unique attributes or behaviors specific to their individual types. Here are some scenarios where the Abstract Document design pattern can be applicable:

- **Content Management Systems (CMS)**: Managing various types of content such as articles, images, videos, each with shared and unique attributes.

- **File Systems**: Handling different types of files (documents, images, audio files, directories) with common attributes like file size and creation date, while allowing for specific attributes.

- **E-commerce Systems**: Managing different product types (physical products, digital downloads, subscriptions) with shared attributes like name and price, plus unique attributes.

- **Medical Records Systems**: Patient records with various types of data (demographics, medical history, test results, prescriptions) sharing common attributes while accommodating specialized ones.

- **Configuration Management**: Handling configuration settings with different types of configuration elements, each with its own set of attributes.

- **Educational Platforms**: Managing various types of learning materials (text content, videos, quizzes, assignments) with common and unique attributes.

- **Project Management Tools**: Different types of tasks (to-do items, milestones, issues) with general and specific attributes.

### Key Indicators

Use this pattern when:

- Documents have diverse and evolving attribute structures
- Dynamically adding new properties is a common requirement
- Decoupling data access from specific formats is crucial
- Maintainability and flexibility are critical for the codebase

## Benefits and Trade-offs

### Benefits

- **Flexibility**: Accommodates varied document structures and properties
- **Extensibility**: Dynamically add new attributes without breaking existing code
- **Maintainability**: Promotes clean and adaptable code due to separation of concerns
- **Reusability**: Typed views enable code reuse for accessing specific attribute types
- **Type Safety**: Maintains type safety while allowing dynamic property handling

### Trade-offs

- **Complexity**: Requires defining interfaces and views, adding implementation overhead
- **Performance**: Might introduce slight performance overhead compared to direct data access
- **Learning Curve**: Developers need to understand the pattern structure

## Running the Example

### Build the Module

```bash
./gradlew :abstract-document:build
```

### Run the Application

```bash
./gradlew :abstract-document:run
```

### Run Tests

```bash
./gradlew :abstract-document:test
```

## Project Structure

```
abstract-document/
├── src/
│   ├── main/kotlin/dev/stevennguyen/abstractdocument/
│   │   ├── AbstractDocument.kt       # Base abstract class
│   │   ├── Document.kt               # Core interface
│   │   ├── App.kt                    # Example application
│   │   └── domain/
│   │       ├── Car.kt                # Car implementation
│   │       ├── Part.kt               # Part implementation
│   │       ├── HasModel.kt           # Model trait
│   │       ├── HasPrice.kt           # Price trait
│   │       ├── HasParts.kt           # Parts trait
│   │       ├── HasType.kt            # Type trait
│   │       └── enumerable/
│   │           └── Property.kt       # Property enum
│   └── test/kotlin/                  # Unit tests
└── build.gradle.kts
```

## References and Credits

- [Design Patterns: Elements of Reusable Object-Oriented Software](https://amzn.to/3w0pvKI)
- [Pattern-Oriented Software Architecture Volume 4: A Pattern Language for Distributed Computing](https://amzn.to/49zRP4R)
- [Patterns of Enterprise Application Architecture](https://amzn.to/3WfKBPR)
- [Abstract Document Pattern (Wikipedia)](https://en.wikipedia.org/wiki/Abstract_Document_Pattern)
- [Dealing with Properties (Martin Fowler)](http://martinfowler.com/apsupp/properties.pdf)
- [Java Design Patterns - Abstract Document](https://github.com/iluwatar/java-design-patterns/tree/master/abstract-document)

## License

This implementation is part of the [kotlin-design-patterns](https://github.com/nxd1184/kotlin-design-patterns) project and is licensed under the MIT License.
