# Java Fundamentals - Modular Learning Structure

## 📚 Overview

This restructured fundamentals module breaks down Java basics into individual, focused topics. Each topic has its own Maven project with executable examples, making it easy to learn and practice specific concepts.

## 🏗️ Module Structure

```
01-fundamentals/
├── syntax/          # Java syntax rules and conventions
├── datatypes/       # Primitive and reference types
├── variables/       # Variable types, scope, and lifetime
├── operators/       # Arithmetic, logical, and comparison operators
├── controlflow/     # If-else, loops, switch statements
├── strings/         # String manipulation and methods
├── arrays/          # Array creation, manipulation, and algorithms
├── methods/         # Method definition, parameters, return types
├── threads/         # Basic threading and concurrency
└── fileio/         # File input/output operations
```

## 🚀 How to Run Each Topic

Each subtopic is an independent Maven project. You can run them in several ways:

### Option 1: Run ALL topics at once
```bash
cd 01-fundamentals/
./run-all-fundamentals.sh
```

### Option 2: Run a specific topic
```bash
cd 01-fundamentals/
./run-all-fundamentals.sh syntax    # or datatypes, variables, operators, controlflow
```

### Option 3: Use individual topic scripts
```bash
cd syntax/
./run-syntax-demo.sh
```

### Option 4: Use Maven directly
```bash
cd syntax/
mvn clean compile exec:java
```

### Option 5: Use Maven profile (shortcut)
```bash
cd syntax/
mvn -Prun
```

## 📖 Learning Path

### **Recommended Order:**

1. **🔧 [Syntax](syntax/)** ✅ **COMPLETED** - Java syntax rules, naming conventions, comments
   - Class structure and declarations
   - Naming conventions (camelCase, PascalCase)
   - Comment types (single-line, multi-line, Javadoc)
   - Code blocks and braces

2. **🔢 [Data Types](datatypes/)** ✅ **COMPLETED** - All Java data types and conversions
   - 8 primitive types (byte, short, int, long, float, double, char, boolean)
   - Reference types and objects
   - Type conversion and casting
   - Wrapper classes and autoboxing
   - Literals and constants

3. **📦 [Variables](variables/)** ✅ **COMPLETED** - Variable types, scope, and lifecycle
   - Local variables
   - Instance variables (fields)
   - Static variables (class variables)
   - Final variables (constants)
   - Variable scope and shadowing

4. **⚡ [Operators](operators/)** ✅ **COMPLETED** - All Java operators and expressions
   - Arithmetic operators (+, -, *, /, %)
   - Comparison operators (==, !=, <, >, <=, >=)
   - Logical operators (&&, ||, !)
   - Assignment operators (=, +=, -=, etc.)
   - Bitwise and shift operators
   - Unary operators (++, --, !)
   - Ternary operator (? :)
   - Instanceof operator
   - Operator precedence and associativity

5. **🔄 [Control Flow](controlflow/)** ✅ **COMPLETED** - Program flow control
   - If-else statements
   - Switch statements (traditional and enhanced)
   - For loops (traditional and enhanced)
   - While and do-while loops
   - Break and continue statements
   - Nested control structures
   - Exception control flow

6. **📝 [Strings](strings/)** - String manipulation and processing
   - String creation and immutability
   - String methods and operations
   - StringBuilder and StringBuffer
   - String formatting and parsing
   - Regular expressions basics

7. **📊 [Arrays](arrays/)** - Array operations and algorithms
   - Array declaration and initialization
   - Multi-dimensional arrays
   - Array manipulation and searching
   - Sorting algorithms
   - Array utilities

8. **🔧 [Methods](methods/)** - Method definition and usage
   - Method declaration and parameters
   - Return types and values
   - Method overloading
   - Variable arguments (varargs)
   - Recursion

9. **🧵 [Threads](threads/)** - Basic concurrency concepts
   - Thread creation and lifecycle
   - Runnable interface
   - Thread synchronization basics
   - Thread communication
   - Common threading patterns

10. **📁 [File I/O](fileio/)** - File operations and data persistence
    - File and directory operations
    - Reading and writing text files
    - Binary file operations
    - Streams and readers/writers
    - File system navigation

## 🎯 Learning Features

### **Each Topic Includes:**
- ✅ **Comprehensive Examples**: Real-world code demonstrating concepts
- ✅ **Detailed Comments**: Extensive documentation explaining each feature
- ✅ **Progressive Complexity**: Simple to advanced examples in each topic
- ✅ **Independent Maven Projects**: Run and experiment with each topic separately
- ✅ **Best Practices**: Industry-standard coding patterns and conventions

### **What You'll Learn:**
- 🔥 **Core Java Syntax**: Master the fundamental building blocks
- 🚀 **Data Handling**: Work with all Java data types effectively
- 💡 **Problem Solving**: Use control structures to build logic
- 🛠️ **Code Organization**: Structure code with methods and proper scope
- 📚 **Real Applications**: File I/O and basic threading for practical programs

## 🔧 Technical Requirements

- **Java**: 25 LTS (Oracle JDK)
- **Maven**: 3.9.11 or later
- **Operating System**: macOS, Linux, or Windows

## 📋 Quick Start Guide

1. **Choose a topic** from the list above
2. **Navigate to the topic directory**:
   ```bash
   cd /path/to/java/01-fundamentals/[topic]/
   ```
3. **Run the demo**:
   ```bash
   ./run-[topic]-demo.sh
   ```
4. **Study the source code** in `src/main/java/[topic]/`
5. **Experiment** by modifying the examples
6. **Move to the next topic** when ready

## 💡 Tips for Learning

- **Practice Each Topic**: Don't just read - modify and experiment with the code
- **Follow the Order**: Topics build upon previous concepts
- **Take Notes**: Document what you learn and any questions
- **Experiment**: Try variations and see what happens
- **Debug**: Use print statements to understand program flow

## 🔗 What's Next?

After completing all fundamentals topics, you'll be ready for:

- **02-oop**: Object-Oriented Programming concepts
- **03-collections**: Java Collections Framework
- **04-advanced-features**: Modern Java features (Generics, Lambda, Streams)
- **05-exception-handling**: Error handling and debugging

## 📞 Getting Help

If you encounter issues:

1. Check the Maven setup with: `mvn --version`
2. Ensure Java is properly configured: `java --version`
3. Review the error messages carefully
4. Try running with verbose output: `mvn -X clean compile exec:java`

---

**Happy Learning! 🚀**

Master these fundamentals and you'll have a solid foundation for advanced Java development.