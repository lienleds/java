#!/bin/bash

echo "🔧 Running Java Control Flow Demo with Maven"
echo "============================================"

# Navigate to the controlflow directory
cd "$(dirname "$0")"

# Check if pom.xml exists
if [ ! -f "pom.xml" ]; then
    echo "❌ Error: pom.xml not found in current directory"
    exit 1
fi

echo "📁 Current directory: $(pwd)"
echo "🔨 Compiling and running with Maven..."

# Clean, compile and run using Maven
mvn clean compile exec:java

echo -e "\n✅ Java Control Flow Demo completed!"
echo "💡 You can also run with: mvn -Prun"