#!/bin/bash

# 📝 Java File I/O: Text Processing Demo Runner
# Executes comprehensive text processing demonstration

echo "🚀 Starting Text Processing Demo..."
echo "===================================="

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
echo "🎯 Executing Text Processing Demo:"
echo "-----------------------------------"

mvn exec:java -Dexec.mainClass="fileio.textprocessing.TextProcessingDemo" -q

if [ $? -eq 0 ]; then
    echo ""
    echo "🎉 Text Processing Demo completed successfully!"
    echo "📚 Covered topics:"
    echo "   • Character encoding (UTF-8, ASCII, Unicode, ISO-8859-1)"
    echo "   • Text file reading and writing with various encodings"
    echo "   • CSV processing with Apache Commons CSV"
    echo "   • Properties file handling and configuration management"
    echo "   • Regular expressions for text processing"
    echo "   • Unicode and multi-language text handling"
    echo "   • Text parsing, analysis, and validation"
    echo "   • Performance optimization techniques"
    echo ""
    echo "📖 Next steps:"
    echo "   → Run binary-operations demo: cd ../binary-operations && ./run-binary-operations.sh"
    echo "   → Or explore all fundamentals: cd .. && ./run-fundamentals.sh"
else
    echo ""
    echo "❌ Demo execution failed!"
    exit 1
fi