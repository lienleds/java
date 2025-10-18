#!/bin/bash

# Java Fundamentals - Methods Demo Runner
# This script compiles and runs the comprehensive methods demonstration

echo "🚀 Java Fundamentals - Methods Demo"
echo "=================================="
echo "📁 Current directory: $(pwd)"
echo ""

# Check if we're in the right directory
if [[ ! -f "pom.xml" ]]; then
    echo "❌ Error: pom.xml not found. Please run this script from the methods directory."
    exit 1
fi

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "❌ Error: Maven is not installed or not in PATH."
    echo "Please install Maven and try again."
    exit 1
fi

# Clean and compile the project
echo "🔧 Cleaning and compiling the project..."
mvn clean compile -q

if [ $? -ne 0 ]; then
    echo "❌ Compilation failed!"
    exit 1
fi

echo "✅ Compilation successful!"
echo ""

# Run the methods demo
echo "🎯 Running Methods Demo..."
echo "----------------------------------------"
mvn exec:java -Dexec.mainClass="methods.MethodsDemo" -q

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Methods demo completed successfully!"
else
    echo ""
    echo "❌ Demo execution failed!"
    exit 1
fi

echo ""
echo "📚 Learn More:"
echo "   • Review the source code: src/main/java/methods/MethodsDemo.java"
echo "   • Experiment with creating your own methods"
echo "   • Try implementing different design patterns using methods"
echo ""
echo "🎓 Key Concepts Covered:"
echo "   • Method declaration and syntax"
echo "   • Parameters and return types"
echo "   • Method overloading"
echo "   • Static vs instance methods"
echo "   • Variable arguments (varargs)"
echo "   • Recursion and recursive algorithms"
echo "   • Method scope and access modifiers"
echo "   • Practical examples and design patterns"