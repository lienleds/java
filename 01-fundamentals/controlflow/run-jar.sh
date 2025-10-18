#!/bin/bash

# Java Fundamentals - LUcontrolflow JAR Demo Runner
# This script builds a JAR file and runs the controlflow demonstration

echo "🚀 Java Fundamentals - LUcontrolflow JAR Demo"
echo "=================================================="
echo "📁 Current directory: $(pwd)"
echo ""

# Check if we're in the right directory
if [[ ! -f "pom.xml" ]]; then
    echo "❌ Error: pom.xml not found. Please run this script from the controlflow directory."
    exit 1
fi

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "❌ Error: Maven is not installed or not in PATH."
    echo "Please install Maven and try again."
    exit 1
fi

# Clean and package into JAR
echo "🔧 Building executable JAR file..."
mvn clean package -q

if [ $? -ne 0 ]; then
    echo "❌ JAR build failed!"
    exit 1
fi

echo "✅ JAR build successful!"

# Find the executable JAR
JAR_FILE=$(find target -name "*-executable.jar" | head -1)

if [[ ! -f "$JAR_FILE" ]]; then
    echo "❌ Executable JAR not found!"
    exit 1
fi

echo "📦 JAR file: $JAR_FILE"
echo "📏 JAR size: $(ls -lh "$JAR_FILE" | awk '{print $5}')"
echo ""

# Run the JAR
echo "🎯 Running LUcontrolflow Demo from JAR..."
echo "----------------------------------------"
java -jar "$JAR_FILE"

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ LUcontrolflow JAR demo completed successfully!"
else
    echo ""
    echo "❌ JAR execution failed!"
    exit 1
fi

echo ""
echo "📚 JAR Information:"
echo "   • JAR file location: $JAR_FILE"
echo "   • To run directly: java -jar $JAR_FILE"
echo "   • JAR contains all dependencies and can run anywhere with Java installed"
echo ""
echo "🎓 JAR Benefits:"
echo "   • Portable - runs on any system with Java"
echo "   • Self-contained - includes all dependencies"
echo "   • Easy distribution and deployment"
echo "   • Professional packaging for Java applications"
