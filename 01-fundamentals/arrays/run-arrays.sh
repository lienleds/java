#!/bin/bash

# Java Fundamentals - Arrays Demo Runner
# This script compiles and runs the comprehensive arrays demonstration

echo "🚀 Java Fundamentals - Arrays Demo"
echo "================================="
echo "📁 Current directory: $(pwd)"
echo ""

# Check if we're in the right directory
if [[ ! -f "pom.xml" ]]; then
    echo "❌ Error: pom.xml not found. Please run this script from the arrays directory."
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

# Run the arrays demo
echo "🎯 Running Arrays Demo..."
echo "----------------------------------------"
mvn exec:java -Dexec.mainClass="arrays.ArraysDemo" -q

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Arrays demo completed successfully!"
else
    echo ""
    echo "❌ Demo execution failed!"
    exit 1
fi

echo ""
echo "📚 Learn More:"
echo "   • Review the source code: src/main/java/arrays/ArraysDemo.java"
echo "   • Experiment with different array operations and algorithms"
echo "   • Try implementing your own searching/sorting algorithms"
echo ""
echo "🎓 Key Concepts Covered:"
echo "   • Array declaration and initialization"
echo "   • Single and multidimensional arrays"
echo "   • Array operations and manipulation"
echo "   • Searching and sorting algorithms"
echo "   • Array utilities (java.util.Arrays)"
echo "   • Arrays vs ArrayList comparison"
echo "   • Jagged arrays and practical examples"