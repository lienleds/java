#!/bin/bash

# 🛡️ Java Exception Handling Demo Runner
# Executes comprehensive exception handling demonstration

echo "🚀 Starting Exception Handling Demo..."
echo "======================================"

# Build the project
echo "🔨 Building Maven project..."
mvn clean compile -q

if [ $? -ne 0 ]; then
    echo "❌ Build failed!"
    exit 1
fi

echo "✅ Build successful!"
echo ""

# Run the demonstration
echo "🎯 Executing Exception Handling Demo:"
echo "--------------------------------------"

mvn exec:java -Dexec.mainClass="exceptions.ExceptionHandlingDemo" -q

if [ $? -eq 0 ]; then
    echo ""
    echo "🎉 Exception Handling Demo completed successfully!"
    echo "📚 Covered topics:"
    echo "   • Exception hierarchy (Throwable, Exception, Error, RuntimeException)"
    echo "   • Try-catch-finally blocks and resource management"
    echo "   • Checked vs unchecked exceptions"
    echo "   • Custom exception creation and best practices"
    echo "   • Exception chaining and cause analysis"
    echo "   • Multi-catch and try-with-resources"
    echo "   • Exception handling patterns and strategies"
    echo "   • Logging and error reporting with SLF4J"
    echo "   • Recovery strategies and graceful degradation"
    echo "   • Performance considerations and anti-patterns"
    echo ""
    echo "📖 Next steps:"
    echo "   → Apply to other modules: OOP, Collections, Advanced Features"
    echo "   → Integrate with FileIO: cd ../fileio && explore exception handling"
    echo "   → Run all fundamentals: cd .. && ./run-all-fundamentals.sh"
else
    echo ""
    echo "❌ Demo execution failed!"
    exit 1
fi