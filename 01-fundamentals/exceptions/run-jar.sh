#!/bin/bash

# 🛡️ JAR Execution Script for Exception Handling Demo

echo "🚀 Running Exception Handling Demo from JAR..."
echo "=============================================="

# Check if JAR exists
JAR_FILE="target/java-fundamentals-exceptions-1.0.0-executable.jar"

if [ ! -f "$JAR_FILE" ]; then
    echo "📦 JAR not found. Building project..."
    mvn clean package -q
    
    if [ $? -ne 0 ]; then
        echo "❌ Build failed!"
        exit 1
    fi
    echo "✅ Build completed!"
fi

# Execute JAR
echo "⚡ Executing JAR file..."
echo "------------------------"

java -jar "$JAR_FILE"

if [ $? -eq 0 ]; then
    echo ""
    echo "🎉 Exception Handling JAR execution completed!"
    echo "📊 JAR info:"
    ls -lh "$JAR_FILE" | awk '{print "   Size: " $5 ", Modified: " $6 " " $7 " " $8}'
else
    echo ""
    echo "❌ JAR execution failed!"
    exit 1
fi