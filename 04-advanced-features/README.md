# 🚀 Advanced Java Features Module

## 🎯 Learning Objectives

Master advanced Java language features that enable modern, efficient, and expressive programming. This module covers the most important features introduced in Java 8+ that have revolutionized Java development.

## 📚 Topics Covered

### 1. Generics 🧬
- **Type Parameters**: Creating generic classes and methods
- **Bounded Type Parameters**: Restricting type parameters with extends/super
- **Wildcards**: Upper bounds (?extends), lower bounds (?super), unbounded (?)
- **Type Erasure**: Understanding runtime behavior of generics
- **PECS Principle**: Producer Extends, Consumer Super pattern
- **Generic Methods**: Static and instance generic methods

### 2. Lambda Expressions 🎭
- **Functional Programming**: Introducing functional paradigms to Java
- **Lambda Syntax**: Parameter lists, arrow operator, expression/block bodies
- **Method References**: Shorthand notation for simple lambda expressions
- **Variable Capture**: Effectively final variables in lambda scope
- **Functional Interfaces**: Single abstract method interfaces
- **Built-in Functional Interfaces**: Predicate, Function, Consumer, Supplier

### 3. Stream API 🌊
- **Stream Creation**: From collections, arrays, generators, builders
- **Intermediate Operations**: filter, map, flatMap, distinct, sorted, limit
- **Terminal Operations**: collect, reduce, forEach, count, min, max
- **Parallel Streams**: Leveraging multi-core processors
- **Stream Performance**: When to use streams vs traditional loops
- **Infinite Streams**: generate, iterate for unbounded data

### 4. Optional 📦
- **Null Safety**: Avoiding NullPointerException
- **Optional Creation**: empty(), of(), ofNullable()
- **Value Retrieval**: get(), orElse(), orElseGet(), orElseThrow()
- **Functional Operations**: map(), flatMap(), filter()
- **Conditional Actions**: ifPresent(), ifPresentOrElse()
- **Optional Chaining**: Building null-safe operation chains

### 5. Functional Interfaces 🎯
- **@FunctionalInterface**: Annotation and SAM (Single Abstract Method)
- **Core Interfaces**: Function, Predicate, Consumer, Supplier
- **Primitive Specializations**: IntPredicate, ToIntFunction, etc.
- **Binary Operations**: BinaryOperator, Comparator
- **Function Composition**: andThen(), compose()
- **Custom Functional Interfaces**: Creating domain-specific interfaces

### 6. Method References 🔗
- **Static Method References**: Class::staticMethod
- **Instance Method References**: object::instanceMethod, Class::instanceMethod
- **Constructor References**: Class::new, Array::new
- **Bound vs Unbound**: Pre-bound instances vs parameter-supplied instances
- **Performance Benefits**: Avoiding lambda overhead
- **Readability**: When method references improve code clarity

### 7. Collectors 📊
- **Basic Collectors**: toList(), toSet(), toMap()
- **Grouping Operations**: groupingBy(), partitioningBy()
- **Statistical Collectors**: counting(), averagingInt(), summarizingInt()
- **String Operations**: joining() with delimiters and affixes
- **Downstream Collectors**: Nested collection operations
- **Custom Collectors**: Creating reusable collection strategies

### 8. CompletableFuture ⚡
- **Asynchronous Programming**: Non-blocking operations
- **Future Composition**: thenApply(), thenCompose(), thenCombine()
- **Exception Handling**: exceptionally(), handle()
- **Combining Futures**: allOf(), anyOf()
- **Thread Pool Control**: Custom executors
- **Reactive Programming**: Building responsive applications

### 9. Modern Java Syntax ✨
- **Var Keyword**: Local variable type inference (Java 10+)
- **Switch Expressions**: Expression-oriented switch (Java 14+)
- **Text Blocks**: Multi-line string literals (Java 15+)
- **Pattern Matching**: instanceof improvements (Java 16+)
- **Records**: Immutable data carriers (Java 14+)
- **Sealed Classes**: Restricted inheritance hierarchies (Java 17+)

## 🚀 How to Run

### Prerequisites
- Java 17 or higher (required for modern syntax features)
- Maven 3.6+ (optional)

### Running the Demo

#### Option 1: Using Maven
```bash
cd 04-advanced-features
mvn clean compile exec:java
```

#### Option 2: Using Java directly
```bash
# Compile
javac -d target/classes -sourcepath src/main/java \
  src/main/java/com/javalearning/advanced/AdvancedFeaturesDemo.java

# Run
java -cp target/classes com.javalearning.advanced.AdvancedFeaturesDemo
```

#### Option 3: Using the main project script
```bash
cd .. 
./run-examples.sh advanced
```

## 📖 What You'll See

The demo showcases:

1. **Generic Programming** - Type-safe collections and methods
2. **Lambda Expressions** - Functional programming in action
3. **Stream Processing** - Declarative data manipulation
4. **Optional Usage** - Null-safe programming patterns
5. **Functional Interfaces** - Building blocks of functional programming
6. **Method References** - Concise lambda alternatives
7. **Advanced Collectors** - Powerful data aggregation
8. **Async Programming** - CompletableFuture demonstrations
9. **Modern Syntax** - Latest Java language features

## 🎯 Key Learning Outcomes

After completing this module, you'll be able to:

- ✅ **Write type-safe generic code** with proper bounds and wildcards
- ✅ **Use lambda expressions effectively** for functional programming
- ✅ **Process data declaratively** with the Stream API
- ✅ **Handle null values safely** with Optional
- ✅ **Compose complex operations** using functional interfaces
- ✅ **Write concise code** with method references
- ✅ **Aggregate data powerfully** with advanced collectors
- ✅ **Program asynchronously** with CompletableFuture
- ✅ **Use modern Java syntax** for cleaner, more expressive code

## 🔧 Performance Considerations

### Stream API Performance
| Operation | Performance Note |
|-----------|-----------------|
| Parallel Streams | Best for CPU-intensive operations on large datasets |
| Sequential Streams | Better for I/O operations and small datasets |
| Primitive Streams | Use IntStream, LongStream for better performance |
| Short-circuiting | findFirst(), anyMatch() can improve performance |

### Lambda vs Method References
- **Method References**: Generally more performant, better for JIT optimization
- **Lambda Expressions**: More flexible, suitable for complex logic
- **Anonymous Classes**: Avoid for functional interfaces, use lambdas instead

## 💡 Best Practices

### Generics
- Use bounded wildcards for API flexibility
- Prefer `List<String>` over raw `List`
- Follow PECS (Producer Extends, Consumer Super) principle
- Avoid generic arrays, use `List<T>` instead

### Stream API
- Use appropriate stream type (sequential vs parallel)
- Avoid side effects in stream operations
- Prefer method references over lambda expressions when possible
- Don't reuse stream instances

### Optional
- Use as return type, not for fields or parameters
- Prefer `orElse()` for constants, `orElseGet()` for computations
- Don't use `Optional.get()` without checking `isPresent()`
- Use `flatMap()` to avoid `Optional<Optional<T>>`

### Modern Java
- Use `var` judiciously - when type is obvious from context
- Prefer switch expressions over switch statements
- Use text blocks for multi-line strings
- Leverage pattern matching for cleaner instanceof checks

## 🔗 Real-World Applications

### Stream API Use Cases
- **Data Processing**: ETL operations, log analysis
- **Reporting**: Aggregating business metrics
- **Validation**: Complex business rule checking
- **Transformation**: Converting between data formats

### CompletableFuture Use Cases
- **Microservices**: Calling multiple services concurrently
- **I/O Operations**: Non-blocking file/network operations
- **Caching**: Asynchronous cache population
- **Batch Processing**: Parallel task execution

### Optional Use Cases
- **Configuration**: Optional settings and parameters
- **Database Operations**: Nullable query results
- **API Responses**: Missing or optional data
- **Chain Operations**: Null-safe method chaining

## 📈 Evolution Timeline

| Java Version | Key Features |
|-------------|--------------|
| Java 8 | Lambda expressions, Stream API, Optional, Method References |
| Java 9 | Optional improvements, Stream enhancements |
| Java 10 | Local variable type inference (var) |
| Java 11 | String methods, Optional enhancements |
| Java 14 | Switch expressions, Records (preview) |
| Java 15 | Text blocks |
| Java 16 | Pattern matching for instanceof |
| Java 17 | Sealed classes, Pattern matching enhancements |

## 🔗 Next Steps

After mastering advanced features, you're ready for:
- **05-exception-handling**: Robust error management strategies
- **06-file-io**: File system operations and I/O streams
- **07-multithreading**: Concurrent and parallel programming

## 📚 Additional Resources

- [Oracle Lambda Tutorial](https://docs.oracle.com/javase/tutorial/java/javaOO/lambdaexpressions.html)
- [Stream API Guide](https://docs.oracle.com/javase/8/docs/api/java/util/stream/package-summary.html)
- [Modern Java in Action](https://www.manning.com/books/modern-java-in-action) - Comprehensive modern Java guide
- [Java Language Specification](https://docs.oracle.com/javase/specs/) - Official language documentation

---
**🎓 Advanced Features = Modern Java Mastery!** These features are essential for writing professional, maintainable, and efficient Java applications in today's development landscape.