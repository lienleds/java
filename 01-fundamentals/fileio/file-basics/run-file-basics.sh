#!/bin/bash

# 📄 Java File I/O: File Basics Demo Runner
# Executes comprehensive file basics demonstration

echo "🚀 Starting File Basics Demo..."
echo "================================="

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
echo "🎯 Executing File Basics Demo:"
echo "-------------------------------"

mvn exec:java -Dexec.mainClass="fileio.basics.FileBasicsDemo" -q

if [ $? -eq 0 ]; then
    echo ""
    echo "🎉 File Basics Demo completed successfully!"
    echo "📚 Covered topics:"
    echo "   • File class fundamentals and file system concepts"
    echo "   • Creating, deleting, and checking file existence"
    echo "   • File properties: size, timestamps, attributes"
    echo "   • Directory creation, listing, and traversal"
    echo "   • Path resolution and canonical paths"
    echo "   • Cross-platform file handling"
    echo "   • File system information and disk space"
    echo "   • File permissions and access control"
    echo "   • Production file operation patterns"
    echo ""
    echo "📖 Next steps:"
    echo "   → Run text-processing demo: cd ../text-processing && ./run-text-processing.sh"
    echo "   → Or explore all FileIO topics: cd .. && ./run-fundamentals.sh"
else
    echo ""
    echo "❌ Demo execution failed!"
    exit 1
fi