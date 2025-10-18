#!/bin/bash

# =====================================================
# 🧵 Java Threads and Concurrency Demo Runner
# =====================================================

set -e  # Exit on any error

echo "🚀 Starting Threads and Concurrency Demo..."
echo "======================================"

# Check if Maven is available
if ! command -v mvn &> /dev/null; then
    echo "❌ Maven is not installed or not in PATH"
    echo "Please install Maven to run this demo"
    exit 1
fi

echo "🔨 Building Maven project..."
if mvn clean compile -q; then
    echo "✅ Build successful!"
else
    echo "❌ Build failed!"
    exit 1
fi

echo ""
echo "🎯 Executing Threads Demo:"
echo "--------------------------------------"

# Run the main class
mvn exec:java -Dexec.mainClass="threads.ThreadsDemo" -q

if [ $? -eq 0 ]; then
    echo ""
    echo "🎉 Threads demo completed successfully!"
else
    echo ""
    echo "❌ Demo execution failed!"
    exit 1
fi

echo ""
echo "📚 Learn More:"
echo "   • Review the source code: src/main/java/threads/ThreadsDemo.java"
echo "   • Experiment with different thread pool configurations"
echo "   • Try implementing your own synchronization patterns"
echo "   • Explore java.util.concurrent package documentation"
echo ""
echo "🎓 Key Concepts Covered:"
echo "   • Thread creation and lifecycle management"
echo "   • Synchronization mechanisms (synchronized, locks)"
echo "   • Wait/notify communication patterns"
echo "   • Executor framework and thread pools"
echo "   • Concurrent collections and atomic variables"
echo "   • Producer-consumer and other threading patterns"
echo "   • Best practices and common anti-patterns"
echo ""
echo "⚠️  Thread Safety Reminders:"
echo "   • Always handle InterruptedException properly"
echo "   • Use thread pools instead of creating threads manually"
echo "   • Prefer immutable objects for thread safety"
echo "   • Design for graceful shutdown"