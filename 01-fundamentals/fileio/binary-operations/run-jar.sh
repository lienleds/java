#!/bin/bash

# =====================================================
# 🗂️ Java FileIO Binary Operations JAR Runner
# =====================================================

set -e

echo "🚀 Running Binary Operations Demo from JAR..."
echo "==============================================="

JAR_NAME="java-fundamentals-fileio-binary-1.0.0-executable.jar"
JAR_PATH="target/$JAR_NAME"

# Check if JAR exists, build if not
if [ ! -f "$JAR_PATH" ]; then
    echo "📦 JAR not found. Building project..."
    
    if ! command -v mvn &> /dev/null; then
        echo "❌ Maven is not installed or not in PATH"
        exit 1
    fi
    
    mvn clean package -q
    
    if [ $? -eq 0 ]; then
        echo "✅ Build completed!"
    else
        echo "❌ Build failed!"
        exit 1
    fi
fi

# Run the JAR
echo "⚡ Executing JAR file..."
echo "------------------------"
java -jar "$JAR_PATH"

if [ $? -eq 0 ]; then
    echo ""
    echo "🎉 Binary Operations JAR execution completed!"
    
    # Show JAR info
    if [ -f "$JAR_PATH" ]; then
        JAR_SIZE=$(ls -lh "$JAR_PATH" | awk '{print $5}')
        JAR_DATE=$(ls -l "$JAR_PATH" | awk '{print $6, $7, $8}')
        echo "📊 JAR info:"
        echo "   Size: $JAR_SIZE, Modified: $JAR_DATE"
    fi
else
    echo ""
    echo "❌ JAR execution failed!"
    exit 1
fi