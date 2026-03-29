# Kotlin Design Patterns

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-blue.svg)](https://kotlinlang.org/)
[![Gradle](https://img.shields.io/badge/Gradle-9.4.1-green.svg)](https://gradle.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

A comprehensive collection of software design patterns implemented in Kotlin, inspired by the excellent [java-design-patterns](https://github.com/iluwatar/java-design-patterns) repository. This project demonstrates how classic design patterns can be elegantly implemented using Kotlin's modern language features.

**🚀 This is an active, ongoing project.** More design patterns are continuously being added, each carefully hand-crafted without AI code generation. This repository is for developers who love writing code and want to learn design patterns through real, thoughtful implementations.

## Introduction

Design patterns are reusable solutions to commonly occurring problems in software design. They represent best practices and can speed up the development process by providing tested, proven development paradigms.

This project aims to:
- **Demonstrate** design patterns using idiomatic Kotlin code
- **Leverage** Kotlin's language features (data classes, sealed classes, extension functions, etc.)
- **Provide** practical, runnable examples for each pattern
- **Educate** developers on both design patterns and Kotlin best practices

### Why Kotlin?

Kotlin offers several advantages for implementing design patterns:
- **Concise syntax** reduces boilerplate code
- **Null safety** prevents common runtime errors
- **Extension functions** enable elegant pattern implementations
- **Coroutines** for modern asynchronous patterns
- **Interoperability** with Java ecosystem

## Implemented Patterns

> **Note**: This is a growing collection. More patterns are being actively implemented and will be added regularly.

### Structural Patterns

- **[Abstract Document](abstract-document/)** - Achieve flexibility of untyped languages while retaining type safety

### Coming Soon

More patterns across all categories (Creational, Structural, Behavioral, Concurrency, and more) are in development. Each pattern is hand-coded with care to demonstrate idiomatic Kotlin and best practices.

## Project Structure

```
kotlin-design-patterns/
├── abstract-document/          # Abstract Document pattern implementation
│   ├── src/
│   │   ├── main/kotlin/       # Pattern implementation
│   │   └── test/kotlin/       # Unit tests
│   └── build.gradle.kts
├── platform/                   # Shared platform dependencies
├── build.gradle.kts           # Root build configuration
├── settings.gradle.kts        # Multi-module project settings
└── README.md
```

## Getting Started

### Prerequisites

- **JDK 17** or higher
- **Gradle 9.4.1** (included via Gradle Wrapper)
- **Kotlin 2.0.21** (managed by Gradle)

### Building the Project

Clone the repository:

```bash
git clone https://github.com/nxd1184/kotlin-design-patterns.git
cd kotlin-design-patterns
```

Build all modules:

```bash
./gradlew build
```

On Windows:

```bash
gradlew.bat build
```

### Running Examples

Each design pattern module can be run independently. For example, to run the Abstract Document pattern:

```bash
./gradlew :abstract-document:run
```

### Running Tests

Run all tests:

```bash
./gradlew test
```

Run tests for a specific module:

```bash
./gradlew :abstract-document:test
```

## How to Use This Repository

1. **Browse patterns** - Navigate to individual pattern directories to explore implementations
2. **Read the code** - Each pattern includes well-documented source code
3. **Run examples** - Execute the main application to see patterns in action
4. **Study tests** - Unit tests demonstrate pattern usage and verify behavior
5. **Experiment** - Modify and extend patterns to deepen your understanding

## Contributing

Contributions are welcome! Whether you want to add new patterns, improve existing implementations, or fix bugs, your help is appreciated.

### How to Contribute

1. **Fork the repository**
   ```bash
   git clone https://github.com/nxd1184/kotlin-design-patterns.git
   ```

2. **Create a feature branch**
   ```bash
   git checkout -b feature/new-pattern
   ```

3. **Follow the project structure**
   - Create a new module for each pattern
   - Include comprehensive unit tests
   - Add documentation and examples
   - Follow Kotlin coding conventions

4. **Implement your changes**
   - Write clean, idiomatic Kotlin code
   - Add meaningful comments where necessary
   - Ensure all tests pass

5. **Commit your changes**
   ```bash
   git commit -m "Add [Pattern Name] implementation"
   ```

6. **Push to your fork**
   ```bash
   git push origin feature/new-pattern
   ```

7. **Create a Pull Request**
   - Provide a clear description of your changes
   - Reference any related issues
   - Ensure CI checks pass

### Contribution Guidelines

- **Code Style**: Follow [Kotlin coding conventions](https://kotlinlang.org/docs/coding-conventions.html)
- **Testing**: Include unit tests with good coverage
- **Documentation**: Add clear comments and update README files
- **Commit Messages**: Use clear, descriptive commit messages
- **Module Structure**: Each pattern should be a separate Gradle module

### Adding a New Pattern

When adding a new design pattern:

1. Create a new module directory (e.g., `singleton/`)
2. Add the module to `settings.gradle.kts`
3. Create `build.gradle.kts` with necessary dependencies
4. Implement the pattern in `src/main/kotlin/`
5. Add comprehensive tests in `src/test/kotlin/`
6. Update this README with the new pattern
7. Include a module-specific README explaining the pattern

## Development Setup

### IDE Configuration

This project works best with:
- **IntelliJ IDEA** (recommended)
- **Android Studio**
- **VS Code** with Kotlin extension

Import the project as a Gradle project, and the IDE will automatically configure itself.

### Code Quality

The project uses:
- Kotlin compiler warnings as errors
- JUnit 5 for testing
- SLF4J with Logback for logging

## Resources

### Design Patterns
- [Design Patterns: Elements of Reusable Object-Oriented Software](https://en.wikipedia.org/wiki/Design_Patterns) - The original "Gang of Four" book
- [Refactoring Guru](https://refactoring.guru/design-patterns) - Excellent design patterns reference
- [Java Design Patterns](https://github.com/iluwatar/java-design-patterns) - Original inspiration for this project

### Kotlin
- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html)
- [Kotlin Koans](https://kotlinlang.org/docs/koans.html) - Interactive Kotlin exercises

## License

This project is licensed under the MIT License - see below for details:

```
MIT License

Copyright (c) 2026 Steven Nguyen

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

## Acknowledgments

- Inspired by [iluwatar/java-design-patterns](https://github.com/iluwatar/java-design-patterns)
- Thanks to the Kotlin community for excellent language features and tools
- All contributors who help improve this project

## Contact

- **Author**: Steven Nguyen
- **Project**: [kotlin-design-patterns](https://github.com/nxd1184/kotlin-design-patterns)

---

⭐ If you find this project helpful, please consider giving it a star!
