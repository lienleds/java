#!/bin/bash

# Java Fundamentals - Strings Demo Runner
# This script compiles and runs the comprehensive strings demonstration

echo "🚀 Java Fundamentals - Strings Demo"
echo "=================================="
echo "📁 Current directory: $(pwd)"
echo ""

# Check if we're in the right directory
if [[ ! -f "pom.xml" ]]; then
    echo "❌ Error: pom.xml not found. Please run this script from the strings directory."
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

# Run the strings demo
echo "🎯 Running Strings Demo..."
echo "----------------------------------------"
mvn exec:java -Dexec.mainClass="strings.StringsDemo" -q

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Strings demo completed successfully!"
else
    echo ""
    echo "❌ Demo execution failed!"
    exit 1
fi

echo ""
echo "📚 Learn More:"
echo "   • Review the source code: src/main/java/strings/StringsDemo.java"
echo "   • Experiment with string operations and methods"
echo "   • Try modifying the examples to see different results"
echo ""
echo "🎓 Key Concepts Covered:"
echo "   • String creation and immutability"
echo "   • String methods and operations"
echo "   • StringBuilder vs StringBuffer"
echo "   • String formatting and templates"
echo "   • Regular expressions"
echo "   • Performance considerations"
echo "   • Practical string manipulation examples"